package com.finance.FinancialMotoboy.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.finance.FinancialMotoboy.controller.dtos.RegisterRequest;
import com.finance.FinancialMotoboy.entities.User;

@Service
public class AuthService {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }
    
    public void register(RegisterRequest request) {
        userService.verifyAttributes(request.email(), request.cpf());

        User user = new User(
            null,
            request.name(),
            request.email(),
            passwordEncoder.encode(request.password()),
            request.cpf(),
            request.birthDate()
        );

        userService.save(user);
    }
}
