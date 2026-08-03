package com.extraSecurity.login_and_signup_with_security.service;


import com.extraSecurity.login_and_signup_with_security.dto.ApiResponse;
import com.extraSecurity.login_and_signup_with_security.dto.LoginRequest;
import com.extraSecurity.login_and_signup_with_security.dto.RegisterRequest;

public interface AuthService {

    ApiResponse userLogin(LoginRequest loginRequest);

    ApiResponse userRegister(RegisterRequest registerRequest);

}
