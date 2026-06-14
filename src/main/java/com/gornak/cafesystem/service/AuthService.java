package com.gornak.cafesystem.service;

import com.gornak.cafesystem.dto.request.LoginRequest;
import com.gornak.cafesystem.dto.request.RegisterRequest;
import com.gornak.cafesystem.dto.response.JwtResponse;
import com.gornak.cafesystem.entity.User;
import com.gornak.cafesystem.enums.Role;
import com.gornak.cafesystem.repository.UserRepository;
import com.gornak.cafesystem.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;

    public JwtResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + request.getEmail());
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(Role.WAITER)
                .build();

        userRepository.save(user);

        return buildJwtResponse(user);
    }

    public JwtResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        return buildJwtResponse(user);
    }

    private JwtResponse buildJwtResponse(User user) {
        String token = jwtTokenProvider.generateToken(user.getEmail());
        return JwtResponse.builder()
                .token(token)
                .email(user.getEmail())
                .name(user.getName())
                .role(user.getRole())
                .build();
    }
}
