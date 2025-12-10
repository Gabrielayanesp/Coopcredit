package com.coopcredit.credit_application_service.infraestructure.adapters.input.rest; // Ojo a tu spelling

import com.coopcredit.credit_application_service.domain.model.Affiliate;
import com.coopcredit.credit_application_service.domain.ports.in.RegisterAffiliateUseCase; // Importamos la INTERFAZ
import com.coopcredit.credit_application_service.infraestructure.web.dto.request.AffiliateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/affiliates")
@RequiredArgsConstructor
public class AffiliateController {

    private final RegisterAffiliateUseCase registerAffiliateUseCase;

    @PostMapping
    public ResponseEntity<Affiliate> register(@Valid @RequestBody AffiliateRequest request) {

        Affiliate affiliateDomain = Affiliate.builder()
                .name(request.getName())
                .email(request.getEmail())
                .documentNumber(request.getDocumentNumber())
                .salary(request.getSalary())
                .affiliationDate(request.getAffiliationDate() != null ? request.getAffiliationDate() : LocalDate.now())
                .build();

        Affiliate createdAffiliate = registerAffiliateUseCase.register(affiliateDomain);

        return new ResponseEntity<>(createdAffiliate, HttpStatus.CREATED);
    }
}