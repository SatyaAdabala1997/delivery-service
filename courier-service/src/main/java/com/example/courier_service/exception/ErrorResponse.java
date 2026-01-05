package com.example.courier_service.exception;

import org.springframework.http.HttpStatus;

public class ErrorResponse {

    private final String error;
    private final String message;
    private final HttpStatus status;

    public ErrorResponse(String error, String message, HttpStatus status) {
        this.error = error;
        this.message = message;
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getStatus() {
        return status;
    }


}
