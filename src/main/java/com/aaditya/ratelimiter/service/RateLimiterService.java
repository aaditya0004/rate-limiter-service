package com.aaditya.ratelimiter.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.aaditya.ratelimiter.dto.RateLimitResponse;

import java.util.concurrent.TimeUnit;

@Service
public class RateLimiterService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    private static final int LIMIT = 5;
    private static final int WINDOW_SECONDS = 60;

    public RateLimitResponse checkRateLimit(String clientId) {

        String key = "rate_limit:" + clientId;

        Long currentCount = redisTemplate.opsForValue().increment(key);

        if (currentCount == 1) {
            // first request → set expiry
            redisTemplate.expire(key, WINDOW_SECONDS, TimeUnit.SECONDS);
        }

        if (currentCount > LIMIT) {
            return new RateLimitResponse(false, 0);
        }
        System.out.println("Client: " + clientId + " Count: " + currentCount);

        return new RateLimitResponse(true, LIMIT - currentCount.intValue());
    }
}