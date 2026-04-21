package com.dhanraj.service;

import com.dhanraj.dto.auth.LoginRequest;
import com.dhanraj.dto.auth.UserRequest;
import com.dhanraj.dto.auth.UserResponse;

public interface UserService {

	
	UserResponse register(UserRequest userRequest);
	
	UserResponse login(LoginRequest loginRequest);
	
}
