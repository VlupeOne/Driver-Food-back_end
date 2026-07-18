package com.finance.FinancialMotoboy.service;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.finance.FinancialMotoboy.controller.dtos.LoginRequest;
import com.finance.FinancialMotoboy.controller.dtos.RegisterRequest;
import com.finance.FinancialMotoboy.entities.User;

import jakarta.servlet.http.HttpServletResponse;

@Service
public class AuthService {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManagerBuilder authenticationManagerBuilder;
    private final JwtService jwtService;
    private final CookieService cookieService;

    public AuthService(UserService userService, PasswordEncoder passwordEncoder,
        AuthenticationManagerBuilder authenticationManagerBuilder, CookieService cookieService, JwtService jwtService) {
            this.userService = userService;
            this.passwordEncoder = passwordEncoder;
            this.authenticationManagerBuilder = authenticationManagerBuilder;
            this.cookieService = cookieService;
            this.jwtService = jwtService;
    }
    
    public void register(RegisterRequest request) {
        userService.verifyAttributes(request.email(), request.cpf());

        User user = new User(
            null,
            request.name(),
            request.email(),
            passwordEncoder.encode(request.password()),
            request.cpf(),
            request.birthDate()
        );

        userService.save(user);
    }

public void authenticate(LoginRequest loginRequest, HttpServletResponse response) {
    try {
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(
                        loginRequest.email(),
                        loginRequest.password());

        Authentication authResult =
                authenticationManagerBuilder.getObject().authenticate(authenticationToken);

        System.out.println("Autenticado!");

        String jwt = jwtService.generateToken(authResult);
        cookieService.addHttpOnlyCookie("jwt", jwt, 7 * 24 * 60 * 60, response);

    } catch (Exception e) {
        e.printStackTrace();
        throw e;
    }
}

}
