package com.example.CTS_Backend.controller;

import com.example.CTS_Backend.dto.AuthResponse;
import com.example.CTS_Backend.dto.LoginRequest;
import com.example.CTS_Backend.dto.RegisterRequest;
import com.example.CTS_Backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request){
       return authService.register(request);
    }

    @GetMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return authService.login(request);
    }
}
