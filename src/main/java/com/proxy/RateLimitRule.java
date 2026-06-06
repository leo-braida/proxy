package com.proxy;

public class RateLimitRule {
    private final int limit;
    private final long windowSizeMs;

    public RateLimitRule(int limit, long windowSizeMs) {
        this.limit = limit;
        this.windowSizeMs = windowSizeMs;
    }

    public int getLimit() {
        return limit;
    }

    public long getWindowSizeMs() {
        return windowSizeMs;
    }
}
