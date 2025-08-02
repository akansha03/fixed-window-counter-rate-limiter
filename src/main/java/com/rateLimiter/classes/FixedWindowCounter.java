package com.rateLimiter.classes;

import com.rateLimiter.impl.RateLimiter;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowCounter implements RateLimiter {

    private static Map<String, RequestWindow> rateLimiters = new ConcurrentHashMap<>();

    private static Map<String, RateLimitConfig> rateLimitConfigMap = new ConcurrentHashMap<>();

    private RateLimitConfig getDefaultConfig(){
        return new RateLimitConfig(1000L, Duration.ofMinutes(1));
    }

    private String getKey(String userId, String endPoint) {
        return userId + ":" + endPoint;
    }

    @Override
    public boolean allowRequests(String userId, String endPoint) {
        String key = getKey(userId, endPoint);

        RateLimitConfig config = rateLimitConfigMap.getOrDefault(key, getDefaultConfig());
        RequestWindow window = rateLimiters.getOrDefault(key, new RequestWindow(System.currentTimeMillis(), 0));
        long currentTime = System.currentTimeMillis();
        if (currentTime - window.windowStartTime <  config.windowTime.toMillis()){
            if (window.requestCount<config.MAX_COUNTER){
                window.requestCount++;
                rateLimiters.put(key, window);
                return true;
            }
            else{
                return false;
            }
        }
        else{
            window.windowStartTime = currentTime;
            window.requestCount = 1;
            rateLimiters.put(key, window);
            return true;
        }
    }

    @Override
    public void updateLimits(String endPoint, RateLimitConfig rateLimitConfig) {
        rateLimitConfigMap.putIfAbsent(endPoint, rateLimitConfig);
    }

    @Override
    public RateLimitStatus getStatus(String userId, String endPoint) {
        RateLimitConfig config = rateLimitConfigMap.getOrDefault(endPoint, getDefaultConfig());
        RequestWindow requestWindow = rateLimiters.get(getKey(userId, endPoint));

        long requestCount = requestWindow != null? requestWindow.requestCount : 0;
        return new RateLimitStatus(config.MAX_COUNTER, requestCount);
    }
}
