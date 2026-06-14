package com.example.CTS_Backend.service;

import com.example.CTS_Backend.dto.AuthResponse;
import com.example.CTS_Backend.dto.LoginRequest;
import com.example.CTS_Backend.dto.RegisterRequest;
import com.example.CTS_Backend.entity.User;
import com.example.CTS_Backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

public class AuthService {

    private  UserRepository userRepository;
    private  PasswordEncoder passwordEncoder;
    private JwtService jwtService;

    public AuthResponse register(RegisterRequest request){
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

    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow();
        if(!passwordEncoder.matches(
                user.getPassword(),request.getPassword()
        )){
            throw new RuntimeException("User credentials incorrect");
        }

        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token);
    }
}
