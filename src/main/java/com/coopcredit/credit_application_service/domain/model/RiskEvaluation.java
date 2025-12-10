package com.coopcredit.credit_application_service.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RiskEvaluation {
    private Integer score;         // 300 - 950
    private String riskLevel;      // HIGH, MEDIUM, LOW
    private String detail;
}