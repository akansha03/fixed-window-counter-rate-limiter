package com.rateLimiter.classes;

import java.time.Duration;

public class RateLimitConfig {

    long MAX_COUNTER;
    Duration windowTime;


    public RateLimitConfig(long MAX_COUNTER, Duration windowTime) {
        this.MAX_COUNTER = MAX_COUNTER;
        this.windowTime = windowTime;
    }
}
