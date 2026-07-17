package com.finance.FinancialMotoboy.service;

import org.springframework.stereotype.Service;

import com.finance.FinancialMotoboy.controller.dtos.RegisterRequest;
import com.finance.FinancialMotoboy.entities.User;

@Service
public class AuthService {
    private final UserService userService;

    public AuthService(UserService userService) {
        this.userService = userService;
    }
    
    public void register(RegisterRequest request) {
        userService.verifyAttributes(request.email(), request.cpf());

        User user = new User(
            null,
            request.name(),
            request.email(),
            request.password(),
            request.cpf(),
            request.birthDate()
        );

        userService.save(user);
    }
}
