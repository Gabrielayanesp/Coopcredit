package com.coopcredit.credit_application_service.infraestructure.adapters.input.rest;

import com.coopcredit.credit_application_service.application.usecases.RequestCreditUseCaseImpl;
import com.coopcredit.credit_application_service.domain.model.CreditApplication;
import com.coopcredit.credit_application_service.domain.ports.in.RequestCreditUseCase;
import com.coopcredit.credit_application_service.infraestructure.web.dto.request.CreditApplicationRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/credits")
@RequiredArgsConstructor
public class CreditApplicationController {

    private final RequestCreditUseCase requestCreditUseCase;

    @PostMapping
    public ResponseEntity<CreditApplication> requestCredit(@Valid @RequestBody CreditApplicationRequest request) {

        CreditApplication application = requestCreditUseCase.requestCredit(
                request.getAffiliateId(),
                request.getAmount(),
                request.getTermInMonths()
        );

        return new ResponseEntity<>(application, HttpStatus.CREATED);
    }
}