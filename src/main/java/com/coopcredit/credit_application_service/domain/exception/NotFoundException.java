package com.coopcredit.credit_application_service.domain.exception;

// It is a class that inherits from RuntimeException to be able to stop the flow when something does not exist
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}