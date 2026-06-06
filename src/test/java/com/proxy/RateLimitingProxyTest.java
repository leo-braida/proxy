package com.proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RateLimitingProxyTest {

    @Mock
    private ApiGateway mockRealGateway;

    @Mock
    private RateLimiter mockRateLimiter;

    private RateLimitRule rule;
    private RateLimitingProxy proxy;

    @BeforeEach
    public void setUp() {
        rule = new RateLimitRule(5, 60000);
        proxy = new RateLimitingProxy(mockRealGateway, mockRateLimiter, rule);
    }

    @Test
    public void testHandleRequestWhenAllowedDelegatesToRealGateway() {
        ApiRequest request = new ApiRequest("client-1", "/data");
        ApiResponse mockResponse = new ApiResponse(200, "Real Data", Map.of());
        
        when(mockRateLimiter.isAllowed("client-1", rule)).thenReturn(true);
        when(mockRealGateway.handleRequest(request)).thenReturn(mockResponse);

        ApiResponse actualResponse = proxy.handleRequest(request);

        assertNotNull(actualResponse);
        assertEquals(200, actualResponse.getStatusCode());
        assertEquals("Real Data", actualResponse.getBody());
        verify(mockRealGateway, times(1)).handleRequest(request);
    }

    @Test
    public void testHandleRequestWhenBlockedReturns429AndDoesNotCallRealGateway() {
        ApiRequest request = new ApiRequest("client-1", "/data");
        
        when(mockRateLimiter.isAllowed("client-1", rule)).thenReturn(false);

        ApiResponse actualResponse = proxy.handleRequest(request);

        assertNotNull(actualResponse);
        assertEquals(429, actualResponse.getStatusCode());
        assertEquals("Too Many Requests", actualResponse.getBody());
        verify(mockRealGateway, never()).handleRequest(any());
    }
}
