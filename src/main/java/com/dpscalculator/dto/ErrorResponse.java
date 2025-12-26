package com.dpscalculator.dto;

public class ErrorResponse {
    private String error;
    private String message;
    private int statusCode;

    public ErrorResponse(String error, String message, int statusCode) {
        this.error = error;
        this.message = message;
        this.statusCode = statusCode;
    }

    public String getError() { return error; }
    public String getMessage() { return message; }
    public int getStatusCode() { return statusCode; }
}
