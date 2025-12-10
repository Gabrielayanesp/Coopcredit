package com.coopcredit.credit_application_service.domain.ports.in;

import com.coopcredit.credit_application_service.domain.model.CreditApplication;

public interface RequestCreditUseCase {
    CreditApplication requestCredit(Long affiliateId, Double amount, Integer termInMonths);
}