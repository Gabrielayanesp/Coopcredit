package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.mapper;

import com.coopcredit.credit_application_service.domain.model.Affiliate;
import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity.AffiliateEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

// This mapper converts Domain Objects to Entities and vice versa
@Mapper(componentModel = "spring")
public interface AffiliatePersistenceMapper {

    // From Domain to Entity
    AffiliateEntity toEntity(Affiliate affiliate);

    // From Entity to Domain
    Affiliate toDomain(AffiliateEntity entity);
}