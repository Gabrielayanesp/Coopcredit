package com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "affiliates") // Name table in BD
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AffiliateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "document_number", nullable = false, unique = true)
    private String documentNumber;

    private Double salary;

    @Column(name = "affiliation_date")
    private LocalDate affiliationDate;

    @Column(name = "is_active")
    private Boolean isActive;

    // Relationship: One affiliate has many requests
    // mappedBy points to the "affiliate" field in the other entity
    @OneToMany(mappedBy = "affiliate", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CreditApplicationEntity> creditApplications;
}