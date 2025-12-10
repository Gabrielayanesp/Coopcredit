package com.coopcredit.credit_application_service.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Affiliate {
    private Long id;
    private String name;
    private String email;
    private String documentNumber;
    private Double salary;
    private LocalDate affiliationDate;
    private Boolean isActive;

    // Regla de negocio simple
    public boolean canRequestCredit() {
        return Boolean.TRUE.equals(this.isActive) && this.salary > 0;
    }
}