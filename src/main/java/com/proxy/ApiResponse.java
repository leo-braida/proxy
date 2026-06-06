package com.proxy;

import java.util.Collections;
import java.util.Map;

public class ApiResponse {
    private final int statusCode;
    private final String body;
    private final Map<String, String> headers;

    public ApiResponse(int statusCode, String body, Map<String, String> headers) {
        this.statusCode = statusCode;
        this.body = body;
        this.headers = headers != null ? Map.copyOf(headers) : Collections.emptyMap();
    }

    public ApiResponse(int statusCode, String body) {
        this(statusCode, body, Collections.emptyMap());
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getBody() {
        return body;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }
}
