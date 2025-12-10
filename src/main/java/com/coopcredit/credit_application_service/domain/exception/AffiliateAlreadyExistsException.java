package com.coopcredit.credit_application_service.domain.exception;

public class AffiliateAlreadyExistsException extends BusinessException {
    public AffiliateAlreadyExistsException(String message) {
        super(message);
    }
}