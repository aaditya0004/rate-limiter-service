package com.aaditya.ratelimiter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RateLimitResponse {
    private boolean allowed;
    private int remainingRequests;
}
