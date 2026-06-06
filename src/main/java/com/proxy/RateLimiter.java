package com.proxy;

public interface RateLimiter {
    boolean isAllowed(String clientId, RateLimitRule rule);
}
