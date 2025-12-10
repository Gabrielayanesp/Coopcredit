package com.coopcredit.credit_application_service.domain.ports.out;

import com.coopcredit.credit_application_service.domain.model.RiskEvaluation;

public interface RiskCentralPort {
    /// The domain requests an evaluation based on the document, amount, and term
    RiskEvaluation evaluateRisk(String documentNumber, Double amount, Integer term);
}