package com.extraTech.spring_security_10.services;

import com.extraTech.spring_security_10.dto.LoginRequest;
import com.extraTech.spring_security_10.dto.RegisterRequest;

public interface AuthService {

    String registerUser(RegisterRequest registerRequest);

    String loginUser(LoginRequest loginRequest);

}
