package com.finance.FinancialMotoboy.service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.finance.FinancialMotoboy.controller.dtos.AddressResponse;
import com.finance.FinancialMotoboy.controller.dtos.DefaultUserResponse;
import com.finance.FinancialMotoboy.controller.dtos.MotoboyResponse;
import com.finance.FinancialMotoboy.controller.dtos.UserResponse;
import com.finance.FinancialMotoboy.entities.Address;
import com.finance.FinancialMotoboy.entities.Motoboy;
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

    public DefaultUserResponse getAuthenticatedUser(Authentication authentication) {
        User user = getAuthenticated(authentication);

        if (user instanceof Motoboy motoboy) {
            return new MotoboyResponse(
                motoboy.getName(),
                motoboy.getEmail(),
                motoboy.getMotorcycle(),
                motoboy.getPlate(),
                toAddressResponse(motoboy.getAddress())
            );
        }

        return new UserResponse(
            user.getName(),
            user.getEmail(),
            user.getCpf(),
            user.getBirthDate()
        );
    }

    public User getAuthenticated(Authentication authentication) {

        String email = authentication.getName();

        User user = repository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
        
        return user;
    }

    private AddressResponse toAddressResponse(Address address) {
        return new AddressResponse(
            address.getCep(),
            address.getLogradouro(),
            address.getComplemento(),
            address.getBairro(),
            address.getLocalidade(),
            address.getUf()
        );
    }


}
