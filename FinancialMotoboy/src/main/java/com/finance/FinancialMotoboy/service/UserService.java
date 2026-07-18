package com.finance.FinancialMotoboy.service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.finance.FinancialMotoboy.controller.dtos.UserResponse;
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

    public void save(User user) {
        repository.save(user);
    }

        public UserResponse getAuthenticatedUser(Authentication authentication) {

        String email = authentication.getName();

        User user = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        return new UserResponse(
                user.getName(),
                user.getEmail(),
                user.getCpf(),
                user.getBirthDate()
        );
    }

}
