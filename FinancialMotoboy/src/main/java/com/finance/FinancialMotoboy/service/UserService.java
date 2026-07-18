package com.finance.FinancialMotoboy.service;
import org.springframework.stereotype.Service;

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

}
