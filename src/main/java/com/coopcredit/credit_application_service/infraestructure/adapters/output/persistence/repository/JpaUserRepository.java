package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.repository;

import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);
}