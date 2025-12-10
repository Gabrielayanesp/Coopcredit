package com.coopcredit.credit_application_service.infraestructure.adapters.output.external;

import com.coopcredit.credit_application_service.domain.model.RiskEvaluation;
import com.coopcredit.credit_application_service.domain.ports.out.RiskCentralPort;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class RiskCentralAdapter implements RiskCentralPort {

    private final RestTemplate restTemplate = new RestTemplate();

    // Apuntamos al controlador Mock que acabamos de crear en el mismo puerto 8080
    private final String RISK_SERVICE_URL = "http://localhost:8080/risk-mock/evaluate";

    @Override
    public RiskEvaluation evaluateRisk(String documentNumber, Double amount, Integer term) {
        try {

            RiskRequest payload = new RiskRequest(documentNumber, amount, term);

            RiskResponse response = restTemplate.postForObject(RISK_SERVICE_URL, payload, RiskResponse.class);

            if (response != null) {
                return RiskEvaluation.builder()
                        .score(response.getScore())
                        .riskLevel(response.getNivelRiesgo())
                        .detail(response.getDetalle())
                        .build();
            }
        } catch (Exception e) {
            System.err.println("WARNING: Risk Service down. Using Fallback.");
            return RiskEvaluation.builder()
                    .score(0)
                    .riskLevel("UNKNOWN")
                    .detail("Service Unavailable")
                    .build();
        }
        return null;
    }

    // --- Internal data ---

    @Data
    @AllArgsConstructor // <--- ¡ESTA ERA LA LÍNEA QUE FALTABA!
    @NoArgsConstructor
    static class RiskRequest {
        private String documento;
        private Double monto;
        private Integer plazo;
    }

    @Data
    @NoArgsConstructor
    static class RiskResponse {
        private String documento;
        private Integer score;
        private String nivelRiesgo;
        private String detalle;
    }
}