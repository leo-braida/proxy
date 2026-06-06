package com.proxy;

public interface ApiGateway {
    ApiResponse handleRequest(ApiRequest request);
}
