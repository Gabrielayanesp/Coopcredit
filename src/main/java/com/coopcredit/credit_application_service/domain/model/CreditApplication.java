package com.coopcredit.credit_application_service.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreditApplication {
    private Long id;
    private Affiliate affiliate;
    private Double amount;
    private Integer termInMonths;
    private String status;       //PENDING, APPROVED, REJECTED
    private LocalDateTime submissionDate;
    private String rejectionReason;

    // Relationship with the evaluation
    private RiskEvaluation riskEvaluation;
}