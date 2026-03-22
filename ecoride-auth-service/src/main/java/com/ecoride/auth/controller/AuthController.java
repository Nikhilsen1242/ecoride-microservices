package com.ecoride.auth.controller;

import org.springframework.web.bind.annotation.*;

import com.ecoride.auth.dto.LoginRequest;
import com.ecoride.auth.dto.RegisterRequest;
import com.ecoride.auth.entity.UserAuth;
import com.ecoride.auth.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        UserAuth user = UserAuth.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(request.getRole())
                .build();

        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return service.login(request.getEmail(), request.getPassword());
    }
}