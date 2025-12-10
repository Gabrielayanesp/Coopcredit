package com.coopcredit.credit_application_service.infraestructure.web.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {
    private String email;
    private String password;
    private String role; // "ROLE_ADMIN" o "ROLE_AFILIADO"
}
