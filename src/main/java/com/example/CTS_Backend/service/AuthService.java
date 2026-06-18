package com.example.CTS_Backend.service;

import com.example.CTS_Backend.dto.AuthResponse;
import com.example.CTS_Backend.dto.LoginRequest;
import com.example.CTS_Backend.dto.RegisterRequest;
import com.example.CTS_Backend.entity.Role;
import com.example.CTS_Backend.entity.User;
import com.example.CTS_Backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }
        User user = User.builder().
                email(request.getEmail()).
                name(request.getName()).
                role("USER").
                password(passwordEncoder.encode(request.getPassword())).
                build();
        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow();
        if (!passwordEncoder.matches(
                request.getPassword(), user.getPassword()
        )) {
            throw new RuntimeException("User credentials incorrect");
        }

        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token);
    }
}
