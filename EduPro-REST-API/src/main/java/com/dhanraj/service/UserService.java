package com.dhanraj.service;

import com.dhanraj.dto.LoginRequest;
import com.dhanraj.dto.RegisterRequest;
import com.dhanraj.dto.UserResponse;

public interface UserService {

	UserResponse registerUser(RegisterRequest registerRequest);
	
	UserResponse loginUser(LoginRequest loginRequest);
	
}
