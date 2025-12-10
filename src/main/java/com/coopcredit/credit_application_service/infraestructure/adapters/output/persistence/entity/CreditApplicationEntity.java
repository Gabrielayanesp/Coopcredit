package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity;



import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "credit_applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditApplicationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-One Affiliate Relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "affiliate_id", nullable = false)
    private AffiliateEntity affiliate;

    private Double amount;

    @Column(name = "term_in_months")
    private Integer termInMonths;

    private String status;

    @Column(name = "submission_date")
    private LocalDateTime submissionDate;

    @Column(name = "rejection_reason")
    private String rejectionReason;

    // One-to-one relationship with evaluation
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "risk_evaluation_id", referencedColumnName = "id")
    private RiskEvaluationEntity riskEvaluation;
}