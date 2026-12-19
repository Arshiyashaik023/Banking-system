
package com.arshiya.banking_web.config;

import com.arshiya.banking_web.repository.AdminRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Value("${ADMIN_USERNAME:}")
    private String username;

    @Value("${ADMIN_PASSWORD:}")
    private String password;

    @Bean
    public CommandLineRunner createAdmin(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (username.isBlank() || password.isBlank()) {
                System.out.println("Admin credentials not configured.");
                return;
            }

            if (!adminRepository.existsByUsername(username)) {

                String hashedPassword =
                        passwordEncoder.encode(password);

                adminRepository.save(username, hashedPassword);

                System.out.println("Initial admin account created.");
            }
        };
    }
}
