package com.finance.FinancialMotoboy.entities;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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

    private String motorcycle;
    private String plate;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id", referencedColumnName = "id")
    private Address address;

    public Motoboy(UUID id, String name, String email, String password, String cpf, LocalDate birthDate, String motorcycle, String plate) {
        super(id, name, email, password, cpf, birthDate);
        this.motorcycle = motorcycle;
        this.plate = plate;
    }

    public Motoboy(UUID id, String name, String email, String password, String cpf, LocalDate birthDate,
        String motorcycle, String plate, Address address) {
        super(id, name, email, password, cpf, birthDate);
        this.motorcycle = motorcycle;
        this.plate = plate;
        this.address = address;
    }

}