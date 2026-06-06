package com.proxy;

public class ApiRequest {
    private final String clientId;
    private final String path;

    public ApiRequest(String clientId, String path) {
        this.clientId = clientId;
        this.path = path;
    }

    public String getClientId() {
        return clientId;
    }

    public String getPath() {
        return path;
    }
}
