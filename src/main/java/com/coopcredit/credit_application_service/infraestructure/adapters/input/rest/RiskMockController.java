package com.coopcredit.credit_application_service.infraestructure.adapters.input.rest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/risk-mock") // special ruta for simulation
public class RiskMockController {

    @PostMapping("/evaluate")
    public ResponseEntity<MockRiskResponse> evaluate(@RequestBody MockRiskRequest request) {
        // SIMULATION
        return ResponseEntity.ok(new MockRiskResponse(
                request.getDocumento(),
                850, // Score alto para que apruebe
                "LOW_RISK",
                "Cliente excelente, aprobar inmediatamente"
        ));
    }

    // internal data for the Mock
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