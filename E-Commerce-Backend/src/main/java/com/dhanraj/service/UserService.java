package com.dhanraj.service;

import com.dhanraj.DTO.LoginRequest;
import com.dhanraj.DTO.UserRequestDTO;
import com.dhanraj.DTO.UserResponseDTO;

public interface UserService {

	UserResponseDTO registerUser(UserRequestDTO userRequestDTO);
	
	String loginUser(LoginRequest loginRequest);
}
