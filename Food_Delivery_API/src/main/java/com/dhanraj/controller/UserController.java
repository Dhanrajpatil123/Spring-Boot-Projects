package com.dhanraj.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.dto.ApiResponse;
import com.dhanraj.dto.auth.LoginRequest;
import com.dhanraj.dto.auth.UserRequest;
import com.dhanraj.dto.auth.UserResponse;
import com.dhanraj.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody UserRequest userRequest){
		
		UserResponse created = userService.register(userRequest);
	
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ApiResponse<>("User registered successfully", true, created));
	}
	
	
	 
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<UserResponse>> login(@Valid @RequestBody LoginRequest loginRequest){
		
		UserResponse userResponse = userService.login(loginRequest);
		
		return ResponseEntity.ok(new ApiResponse<>("Login successful", true, userResponse));
		
	}
	
	
	
}
