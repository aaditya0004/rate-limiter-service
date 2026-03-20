package com.aaditya.ratelimiter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aaditya.ratelimiter.dto.RateLimitRequest;
import com.aaditya.ratelimiter.dto.RateLimitResponse;
import com.aaditya.ratelimiter.service.RateLimiterService;

@RestController
@RequestMapping("/api")
public class RateLimitController {
    @Autowired 
    private RateLimiterService rateLimiterService;

    @PostMapping("/rate-limit")
    public RateLimitResponse checkRateLimit(@RequestBody RateLimitRequest request){
        return rateLimiterService.checkRateLimit(request.getClientId());
    }

    @GetMapping("/health")
    public String health() {
        return "Rate Limiter is running 🚀";
    }
}
