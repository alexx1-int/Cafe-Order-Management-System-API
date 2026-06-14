package com.gornak.cafesystem.config;

import com.gornak.cafesystem.entity.User;
import com.gornak.cafesystem.enums.Role;
import com.gornak.cafesystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByEmail("admin@cafe.com").isEmpty()) {
            userRepository.save(User.builder()
                    .email("admin@cafe.com")
                    .password(passwordEncoder.encode("admin123"))
                    .name("Admin")
                    .role(Role.ADMIN)
                    .build());
        }
        if (userRepository.findByEmail("waiter@cafe.com").isEmpty()) {
            userRepository.save(User.builder()
                    .email("waiter@cafe.com")
                    .password(passwordEncoder.encode("waiter123"))
                    .name("Waiter")
                    .role(Role.WAITER)
                    .build());
        }
    }
}
