package com.proxy;

import java.util.Map;

public class RateLimitingProxy implements ApiGateway {
    private final ApiGateway realGateway;
    private final RateLimiter rateLimiter;
    private final RateLimitRule rule;

    public RateLimitingProxy(ApiGateway realGateway, RateLimiter rateLimiter, RateLimitRule rule) {
        this.realGateway = realGateway;
        this.rateLimiter = rateLimiter;
        this.rule = rule;
    }

    @Override
    public ApiResponse handleRequest(ApiRequest request) {
        if (rateLimiter.isAllowed(request.getClientId(), rule)) {
            return realGateway.handleRequest(request);
        }
        
        return new ApiResponse(
            429, 
            "Too Many Requests", 
            Map.of("X-RateLimit-Limit", String.valueOf(rule.getLimit()))
        );
    }
}
