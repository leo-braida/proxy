package com.proxy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RealApiGatewayTest {

    @Test
    public void testHandleRequestReturns200AndBody() {
        ApiGateway realGateway = new RealApiGateway();
        ApiRequest request = new ApiRequest("client-1", "/users");
        
        ApiResponse response = realGateway.handleRequest(request);
        
        assertNotNull(response);
        assertEquals(200, response.getStatusCode());
        assertEquals("Response from real service at /users", response.getBody());
    }
}
