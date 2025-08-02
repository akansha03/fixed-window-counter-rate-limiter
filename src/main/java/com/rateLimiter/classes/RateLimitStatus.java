package com.rateLimiter.classes;

public class RateLimitStatus {
    long maxRateLimit;
    long consumedLimit;

    public RateLimitStatus(long maxRateLimit, long consumedLimit) {
        this.maxRateLimit = maxRateLimit;
        this.consumedLimit = consumedLimit;
    }
}
