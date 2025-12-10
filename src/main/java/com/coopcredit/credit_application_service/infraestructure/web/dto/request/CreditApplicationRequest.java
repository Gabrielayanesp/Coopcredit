package com.coopcredit.credit_application_service.infraestructure.web.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreditApplicationRequest {

    @NotNull(message = "Affiliate ID is required")
    private Long affiliateId;

    @NotNull(message = "Amount is required")
    @Min(value = 10000, message = "Amount must be at least 10,000")
    private Double amount;

    @NotNull(message = "Term is required")
    @Min(value = 1, message = "Term must be at least 1 month")
    private Integer termInMonths;
}