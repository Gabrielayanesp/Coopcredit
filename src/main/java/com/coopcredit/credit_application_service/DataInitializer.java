package com.coopcredit.credit_application_service;

import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.entity.UserEntity;
import com.coopcredit.credit_application_service.infraestructure.adapters.output.persistence.repository.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final JpaUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Crear Admin si no existe
        if (userRepository.findByUsername("admin@coopcredit.com").isEmpty()) {
            UserEntity admin = UserEntity.builder()
                    .username("admin@coopcredit.com")
                    .password(passwordEncoder.encode("password"))
                    .role("ROLE_ADMIN")
                    .build();
            userRepository.save(admin);
            System.out.println("✅ USUARIO ADMIN CREADO: admin@coopcredit.com / password");
        }
    }
}