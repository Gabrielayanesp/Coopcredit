package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "risk_evaluations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskEvaluationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer score;

    @Column(name = "risk_level")
    private String riskLevel;

    private String detail;

    // Inverse relationship (optional but useful) 1 to 1
    @OneToOne(mappedBy = "riskEvaluation")
    private CreditApplicationEntity creditApplication;
}