package com.proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FixedWindowRateLimiterTest {

    private TimeProvider mockTimeProvider;
    private FixedWindowRateLimiter rateLimiter;
    private RateLimitRule rule;

    @BeforeEach
    public void setUp() {
        mockTimeProvider = mock(TimeProvider.class);
        rateLimiter = new FixedWindowRateLimiter(mockTimeProvider);
        rule = new RateLimitRule(3, 1000);
    }

    @Test
    public void testIsAllowedWithinLimit() {
        when(mockTimeProvider.currentTimeMillis()).thenReturn(1000L);
        
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertTrue(rateLimiter.isAllowed("client-1", rule));
    }

    @Test
    public void testIsAllowedExceedsLimit() {
        when(mockTimeProvider.currentTimeMillis()).thenReturn(1000L);
        
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertFalse(rateLimiter.isAllowed("client-1", rule));
    }

    @Test
    public void testIsAllowedResetsAfterWindowExpires() {
        when(mockTimeProvider.currentTimeMillis()).thenReturn(1000L);
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertFalse(rateLimiter.isAllowed("client-1", rule));

        when(mockTimeProvider.currentTimeMillis()).thenReturn(2001L);
        assertTrue(rateLimiter.isAllowed("client-1", rule));
    }

    @Test
    public void testIsAllowedIndependentClients() {
        when(mockTimeProvider.currentTimeMillis()).thenReturn(1000L);

        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertTrue(rateLimiter.isAllowed("client-1", rule));
        assertFalse(rateLimiter.isAllowed("client-1", rule));

        assertTrue(rateLimiter.isAllowed("client-2", rule));
    }
}
