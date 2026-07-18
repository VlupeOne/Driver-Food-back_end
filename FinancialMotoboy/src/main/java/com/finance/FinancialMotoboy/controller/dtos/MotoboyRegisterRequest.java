package com.finance.FinancialMotoboy.controller.dtos;

import java.time.LocalDate;

public record MotoboyRegisterRequest(
    String name,
    String email,
    String cpf,
    LocalDate birthDate,
    String password,
    String motorcycle,
    String plate
) {

}
