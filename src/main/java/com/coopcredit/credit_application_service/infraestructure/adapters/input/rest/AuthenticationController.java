package com.coopcredit.credit_application_service.infraestructure.adapters.input.rest;

import com.coopcredit.credit_application_service.infraestructure.config.jwt.AuthenticationService;
import com.coopcredit.credit_application_service.infraestructure.web.dto.auth.AuthenticationRequest;
import com.coopcredit.credit_application_service.infraestructure.web.dto.auth.AuthenticationResponse;
import com.coopcredit.credit_application_service.infraestructure.web.dto.auth.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService service;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(service.register(request));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request) {
        return ResponseEntity.ok(service.authenticate(request));
    }
}