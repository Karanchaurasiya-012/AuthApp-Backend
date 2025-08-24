package com.example.dto;

import com.example.model.Role;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
    private Role role;
}
