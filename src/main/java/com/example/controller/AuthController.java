package com.example.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.dto.UserResponse;
import com.example.model.User;
import com.example.service.AuthService;
import com.example.util.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173") 
public class AuthController {

    private final AuthService authService;

 @PostMapping("/login")
public ResponseEntity<UserResponse> login(@RequestBody LoginRequest request) {
    User user = authService.login(request);

    String token = JwtUtil.generateToken(user.getEmail(), user.getRole().name());
    UserResponse resp = new UserResponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole()
    );
    return ResponseEntity.ok()
            .header("Authorization", "Bearer " + token)
            .body(resp);
}


@PostMapping("/register")
public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest request) {
    User user = authService.register(request);
    UserResponse resp = new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    return ResponseEntity.ok(resp);
}
}
