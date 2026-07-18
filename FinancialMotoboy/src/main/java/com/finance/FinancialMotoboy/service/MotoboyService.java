package com.finance.FinancialMotoboy.service;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.finance.FinancialMotoboy.controller.dtos.AddresResponse;
import com.finance.FinancialMotoboy.entities.Address;
import com.finance.FinancialMotoboy.entities.Motoboy;
import com.finance.FinancialMotoboy.entities.User;
import com.finance.FinancialMotoboy.repositories.AddresRepository;
import com.finance.FinancialMotoboy.repositories.MotoboyRepository;

@Service
public class MotoboyService {
    private final UserService userService;
    private final MotoboyRepository repository;
    private final AddresRepository addresRepository;

    public MotoboyService(MotoboyRepository repository, AddresRepository addresRepository, UserService userService) {
        this.repository = repository;
        this.addresRepository = addresRepository;
        this.userService = userService;
    }

    public void save(Motoboy motoboy) {
        repository.save(motoboy);
    }

    public void saveAddress(Authentication authentication, AddresResponse addresResponse) {

        User user = userService.getAuthenticated(authentication);

        Motoboy motoboy = (Motoboy) user;

        Address address = new Address(
            null,
            addresResponse.cep(),
            addresResponse.logradouro(),
            addresResponse.complemento(),
            addresResponse.bairro(),
            addresResponse.localidade(),
            addresResponse.uf(),
            motoboy
        );

        addresRepository.save(address);

        motoboy.setAddress(address);
        repository.save(motoboy);

    }
}
