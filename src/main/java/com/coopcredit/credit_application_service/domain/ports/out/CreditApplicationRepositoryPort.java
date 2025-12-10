package com.coopcredit.credit_application_service.domain.ports.out;

import com.coopcredit.credit_application_service.domain.model.CreditApplication;

public interface CreditApplicationRepositoryPort {
    CreditApplication save(CreditApplication creditApplication);
    // We will add more methods here later when needed
}