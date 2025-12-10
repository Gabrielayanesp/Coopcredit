package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence;

import com.coopcredit.credit_application_service.domain.model.Affiliate;
import com.coopcredit.credit_application_service.domain.ports.out.AffiliateRepositoryPort;
import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity.AffiliateEntity;
import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.mapper.AffiliatePersistenceMapper;
import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.repository.JpaAffiliateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

// This class connects the Domain with the Database
@Component
@RequiredArgsConstructor
public class AffiliatePersistenceAdapter implements AffiliateRepositoryPort {

    private final JpaAffiliateRepository affiliateRepository;
    private final AffiliatePersistenceMapper affiliateMapper;

    @Override
    public Affiliate save(Affiliate affiliate) {
        // 1. Convert domain to entity
        AffiliateEntity entity = affiliateMapper.toEntity(affiliate);

        // 2. Save in database
        AffiliateEntity savedEntity = affiliateRepository.save(entity);

        // 3. Convert back to domain and return
        return affiliateMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Affiliate> findByDocumentNumber(String documentNumber) {
        return affiliateRepository.findByDocumentNumber(documentNumber)
                .map(affiliateMapper::toDomain);
    }

    @Override
    public boolean existsByDocumentNumber(String documentNumber) {
        return affiliateRepository.existsByDocumentNumber(documentNumber);
    }

    @Override
    public boolean existsByEmail(String email) {
        return affiliateRepository.existsByEmail(email);
    }

    @Override
    public Optional<Affiliate> findById(Long id) {
        // We find the entity and convert it to the domain model in a single elegant line
        return affiliateRepository.findById(id)
                .map(affiliateMapper::toDomain);
    }
}