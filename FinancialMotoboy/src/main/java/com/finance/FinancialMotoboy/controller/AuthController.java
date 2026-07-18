package com.finance.FinancialMotoboy.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.FinancialMotoboy.controller.dtos.LoginRequest;
import com.finance.FinancialMotoboy.controller.dtos.MotoboyRegisterRequest;
import com.finance.FinancialMotoboy.service.AuthService;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService service;
    
    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody MotoboyRegisterRequest request) {
        service.register(request);
        return ResponseEntity.status(200).body("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<Void> login(@RequestBody LoginRequest loginRequest, HttpServletResponse response) {
        service.authenticate(loginRequest, response);
        return ResponseEntity.ok().build();
    }

}
