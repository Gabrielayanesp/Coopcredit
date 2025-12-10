package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence;

import com.coopcredit.credit_application_service.domain.model.CreditApplication;
import com.coopcredit.credit_application_service.domain.ports.out.CreditApplicationRepositoryPort;
import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.mapper.CreditApplicationPersistenceMapper;
import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.repository.JpaCreditApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component; // <--- ESTO ES LO QUE FALTA SEGURO
// o import org.springframework.stereotype.Repository;

@Component // <-- Sin esto, Spring no lo ve.
@RequiredArgsConstructor
public class CreditApplicationPersistenceAdapter implements CreditApplicationRepositoryPort {

    private final JpaCreditApplicationRepository creditApplicationRepository;
    private final CreditApplicationPersistenceMapper mapper;

    @Override
    public CreditApplication save(CreditApplication creditApplication) {
        var entity = mapper.toEntity(creditApplication);
        var savedEntity = creditApplicationRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
}