package com.rateLimiter.classes;

public class RequestWindow {
    long windowStartTime;
    long requestCount;

    public RequestWindow(long windowStartTime, long requestCount) {
        this.windowStartTime = windowStartTime;
        this.requestCount = requestCount;
    }
}
