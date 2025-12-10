package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.mapper;

import com.coopcredit.credit_application_service.domain.model.CreditApplication;
import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity.CreditApplicationEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {AffiliatePersistenceMapper.class})
public interface CreditApplicationPersistenceMapper {

    CreditApplicationEntity toEntity(CreditApplication creditApplication);

    CreditApplication toDomain(CreditApplicationEntity entity);
}