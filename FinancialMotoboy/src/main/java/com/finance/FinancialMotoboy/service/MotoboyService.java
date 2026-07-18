package com.finance.FinancialMotoboy.service;

import org.springframework.stereotype.Service;

import com.finance.FinancialMotoboy.entities.Motoboy;
import com.finance.FinancialMotoboy.repositories.MotoboyRepository;

@Service
public class MotoboyService {
    
    private final MotoboyRepository repository;

    public MotoboyService(MotoboyRepository repository) {
        this.repository = repository;
    }

    public void save(Motoboy motoboy) {
        repository.save(motoboy);
    }
}
