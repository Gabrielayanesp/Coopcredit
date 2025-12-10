package com.coopcredit.credit_application_service.application.usecases;

import com.coopcredit.credit_application_service.domain.exception.AffiliateAlreadyExistsException;
import com.coopcredit.credit_application_service.domain.exception.BusinessException;
import com.coopcredit.credit_application_service.domain.model.Affiliate;
import com.coopcredit.credit_application_service.domain.ports.in.RegisterAffiliateUseCase;
import com.coopcredit.credit_application_service.domain.ports.out.AffiliateRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterAffiliateUseCaseImpl implements RegisterAffiliateUseCase {

    private final AffiliateRepositoryPort affiliateRepositoryPort;

    @Override
    @Transactional // Ensures data integrity
    public Affiliate register(Affiliate affiliate) {
        // 1. Validate: Document number must be unique [cite: 31]
        if (affiliateRepositoryPort.existsByDocumentNumber(affiliate.getDocumentNumber())) {
            throw new AffiliateAlreadyExistsException("Affiliate with this document number already exists.");
        }

        // 2. Validate: Email must be unique
        if (affiliateRepositoryPort.existsByEmail(affiliate.getEmail())) {
            throw new AffiliateAlreadyExistsException("Affiliate with this email already exists.");
        }

        // 3. Validate: Salary must be greater than 0 [cite: 32]
        if (affiliate.getSalary() == null || affiliate.getSalary() <= 0) {
            throw new BusinessException("Salary must be greater than zero.");
        }

        // 4. Default business rules
        affiliate.setIsActive(true); // New affiliates are active by default

        // 5. Save and return
        return affiliateRepositoryPort.save(affiliate);
    }
}