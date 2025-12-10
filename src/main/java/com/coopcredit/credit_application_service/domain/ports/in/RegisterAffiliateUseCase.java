package com.coopcredit.credit_application_service.domain.ports.in;

import com.coopcredit.credit_application_service.domain.model.Affiliate;

// Input Port: Defines the action of registering an affiliate
public interface RegisterAffiliateUseCase {
    Affiliate register(Affiliate affiliate);
}