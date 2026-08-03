package com.extraSecurity.login_and_signup_with_security.controller;


import com.extraSecurity.login_and_signup_with_security.dto.LoginRequest;
import com.extraSecurity.login_and_signup_with_security.dto.RegisterRequest;
import com.extraSecurity.login_and_signup_with_security.service.AuthService;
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
    public ResponseEntity<?> userRegister(@Valid @RequestBody RegisterRequest request){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(this.authService.userRegister(request));
    }


    @PostMapping("/login")
    public ResponseEntity<?> userLogin(@Valid @RequestBody LoginRequest request){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(this.authService.userLogin(request));
    }

}
