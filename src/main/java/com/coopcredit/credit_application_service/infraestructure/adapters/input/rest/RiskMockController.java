package com.coopcredit.credit_application_service.infraestructure.adapters.input.rest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Mock Controller that simulates the External Risk Bureau API.
 * This replaces the need for a separate microservice for testing purposes.
 */
@RestController
@RequestMapping("/risk-mock")
public class RiskMockController {

    /**
     * Evaluates credit risk based on the document number.
     * Uses a deterministic algorithm: same document always yields the same score.
     */
    @PostMapping("/evaluate")
    public ResponseEntity<MockRiskResponse> evaluate(@RequestBody MockRiskRequest request) {

        // 1. Generate a numeric seed from the document string (Hash logic)
        int seed = Math.abs(request.getDocumento().hashCode());

        // 2. Calculate Score between 300 and 950 (Business Rule)
        // seed % 651 gives a number between 0 and 650. Adding 300 shifts range to 300-950.
        int score = (seed % 651) + 300;

        // 3. Classify Risk Level based on the Score
        String nivelRiesgo;
        String explanation;

        if (score <= 500) {
            nivelRiesgo = "ALTO_RIESGO"; // High Risk -> Rejected
            explanation = "Score too low. High default probability.";
        } else if (score <= 700) {
            nivelRiesgo = "MEDIO_RIESGO"; // Medium Risk -> Approved (usually)
            explanation = "Moderate score. Approved with conditions.";
        } else {
            nivelRiesgo = "BAJO_RIESGO"; // Low Risk -> Approved
            explanation = "Excellent score. Approved immediately.";
        }

        return ResponseEntity.ok(new MockRiskResponse(
                request.getDocumento(),
                score,
                nivelRiesgo,
                explanation
        ));
    }

    // --- Internal DTOs for the Mock ---

    @Data @NoArgsConstructor @AllArgsConstructor
    static class MockRiskRequest {
        private String documento;
        private Double monto;
        private Integer plazo;
    }

    @Data @AllArgsConstructor
    static class MockRiskResponse {
        private String documento;
        private Integer score;
        private String nivelRiesgo;
        private String detalle;
    }
}