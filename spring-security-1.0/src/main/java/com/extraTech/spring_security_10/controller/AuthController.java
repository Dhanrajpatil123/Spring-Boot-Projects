package com.extraTech.spring_security_10.controller;

import com.extraTech.spring_security_10.dto.LoginRequest;
import com.extraTech.spring_security_10.dto.RegisterRequest;
import com.extraTech.spring_security_10.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth/")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {

        String user = this.authService.registerUser(registerRequest);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(user);
    }


    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody LoginRequest loginRequest) {

        String login = this.authService.loginUser(loginRequest);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(login);
    }

}
