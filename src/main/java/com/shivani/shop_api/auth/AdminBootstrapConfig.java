
package com.shivani.shop_api.auth;

import java.util.Locale;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@Profile("admin-bootstrap")
public class AdminBootstrapConfig {

    @Bean
    @ConditionalOnProperty(
        name = "app.admin.bootstrap.enabled",
        havingValue = "true"
    )
    CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {
            String email = System.getenv("ADMIN_BOOTSTRAP_EMAIL");
            String password = System.getenv("ADMIN_BOOTSTRAP_PASSWORD");

            if (email == null || email.isBlank()
                    || password == null || password.length() < 12) {
                throw new IllegalStateException(
                    "Admin bootstrap requires an email and a password of at least 12 characters"
                );
            }

            email = email.trim().toLowerCase(Locale.ROOT);

            if (userRepository.existsByEmail(email)) {
                throw new IllegalStateException(
                    "Admin bootstrap email already exists; no account was changed"
                );
            }

            User admin = new User();
            admin.setFullName("Development Admin");
            admin.setEmail(email);
            admin.setPasswordHash(passwordEncoder.encode(password));
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);

            System.out.println("Development admin created successfully");
        };
    }
}
