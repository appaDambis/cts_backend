package com.example.CTS_Backend.dto;

import lombok.Data;

@Data   
public class LoginRequest {
    private String name;
    private String email;
    private String password;
}

