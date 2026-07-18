package com.finance.FinancialMotoboy.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.FinancialMotoboy.controller.dtos.AddresResponse;
import com.finance.FinancialMotoboy.service.MotoboyService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/motoboy")
public class MotoboyController {
    private final MotoboyService service;

    public MotoboyController(MotoboyService service) {
        this.service = service;
    }

    @PostMapping("saveAdress")
    public ResponseEntity<Void> saveAdress(Authentication authentication, @RequestBody AddresResponse addresResponse) {
        service.saveAddress(authentication, addresResponse);
        
        return ResponseEntity.ok().build();
    }
    
}
