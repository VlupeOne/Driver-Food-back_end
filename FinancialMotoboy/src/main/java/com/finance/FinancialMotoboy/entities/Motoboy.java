package com.finance.FinancialMotoboy.entities;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Motoboy extends User {

    public Motoboy(UUID id, String name, String email, String password, String cpf, LocalDate birthDate, String motorcycle, String plate) {
        super(id, name, email, password, cpf, birthDate);
        this.motorcycle = motorcycle;
        this.plate = plate;
    }

    private String motorcycle;

    private String plate;

}