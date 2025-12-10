package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.repository;

import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity.AffiliateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaAffiliateRepository extends JpaRepository<AffiliateEntity, Long> {

    // Spring Data automatically implements these methods
    Optional<AffiliateEntity> findByDocumentNumber(String documentNumber);

    boolean existsByDocumentNumber(String documentNumber);

    boolean existsByEmail(String email);
}