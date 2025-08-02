package com.rateLimiter.impl;

import com.rateLimiter.classes.RateLimitConfig;
import com.rateLimiter.classes.RateLimitStatus;

public interface RateLimiter {

    public boolean allowRequests(String userId, String endPoint);
    public void updateLimits(String endPoint, RateLimitConfig rateLimitConfig);
    public RateLimitStatus getStatus(String userId, String endPoint);
}
