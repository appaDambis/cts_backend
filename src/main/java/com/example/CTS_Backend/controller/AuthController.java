package com.example.CTS_Backend.controller;

import com.example.CTS_Backend.dto.AuthResponse;
import com.example.CTS_Backend.dto.LoginRequest;
import com.example.CTS_Backend.dto.RegisterRequest;
import com.example.CTS_Backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
