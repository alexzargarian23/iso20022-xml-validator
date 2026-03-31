package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidation(ValidationException e) {
        return createErrorResponse(HttpStatus.BAD_REQUEST, "Validation Failed", e);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception e) {
        return createErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", e);
    }

    private ResponseEntity<ErrorResponse> createErrorResponse(HttpStatus status,
                                                              String errorType,
                                                              Exception ex) {
        ErrorResponse err = new ErrorResponse(
                status.value(),
                errorType,
                ex.getMessage() != null ? ex.getMessage() : "No error message available"
        );
        return new ResponseEntity<>(err, status);
    }
}