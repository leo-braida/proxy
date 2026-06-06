package com.proxy;

import java.util.HashMap;
import java.util.Map;

public class FixedWindowRateLimiter implements RateLimiter {
    private final TimeProvider timeProvider;
    private final Map<String, Integer> requestCounts = new HashMap<>();
    private final Map<String, Long> windowStarts = new HashMap<>();

    public FixedWindowRateLimiter(TimeProvider timeProvider) {
        this.timeProvider = timeProvider;
    }

    @Override
    public synchronized boolean isAllowed(String clientId, RateLimitRule rule) {
        long currentTime = timeProvider.currentTimeMillis();
        Long windowStart = windowStarts.get(clientId);

        if (windowStart == null || currentTime - windowStart >= rule.getWindowSizeMs()) {
            windowStarts.put(clientId, currentTime);
            requestCounts.put(clientId, 0);
        }

        int currentCount = requestCounts.get(clientId);
        if (currentCount < rule.getLimit()) {
            requestCounts.put(clientId, currentCount + 1);
            return true;
        }

        return false;
    }
}
