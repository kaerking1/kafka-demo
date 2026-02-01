package com.example.dto;

/**
 * API 日志数据结构
 */
public class ApiLog {
    private String path;
    private String method;
    private int statusCode;
    private long executionTime;
    private String requestBody;
    private String responseBody;

    // Getters and Setters
    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(long executionTime) {
        this.executionTime = executionTime;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public String getResponseBody() {
        return responseBody;
    }

    public void setResponseBody(String responseBody) {
        this.responseBody = responseBody;
    }

    @Override
    public String toString() {
        return "ApiLog{" +
                "path='" + path + '\'' +
                ", method='" + method + '\'' +
                ", statusCode=" + statusCode +
                ", executionTime=" + executionTime +
                '}';
    }
}
