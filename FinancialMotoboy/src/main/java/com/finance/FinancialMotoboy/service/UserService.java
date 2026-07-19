package com.finance.FinancialMotoboy.service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.finance.FinancialMotoboy.controller.dtos.DefaultUserResponse;
import com.finance.FinancialMotoboy.entities.User;
import com.finance.FinancialMotoboy.repositories.UserRepository;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void verifyAttributes(String email, String cpf) {
        if (repository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (repository.existsByCpf(cpf)) {
            throw new IllegalArgumentException("CPF already exists");
        }
    }

    public DefaultUserResponse getAuthenticatedUser(Authentication authentication){
        User user = getAuthenticated(authentication);
        return user.toResponse();
    }

    public User getAuthenticated(Authentication authentication) {

        String email = authentication.getName();

        User user = repository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
        
        return user;
    }

}
