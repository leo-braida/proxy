package com.proxy;

public class RealApiGateway implements ApiGateway {
    @Override
    public ApiResponse handleRequest(ApiRequest request) {
        return new ApiResponse(200, "Response from real service at " + request.getPath());
    }
}
