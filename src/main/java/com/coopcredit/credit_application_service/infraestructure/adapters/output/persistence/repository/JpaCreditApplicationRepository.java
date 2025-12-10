package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.repository;

import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity.CreditApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaCreditApplicationRepository extends JpaRepository<CreditApplicationEntity, Long> {
    // Standard CRUD methods
}