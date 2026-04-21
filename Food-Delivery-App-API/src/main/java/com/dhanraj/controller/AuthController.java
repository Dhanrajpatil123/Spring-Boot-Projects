package com.dhanraj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.dto.LoginRequest;
import com.dhanraj.dto.UserDTO;
import com.dhanraj.model.User;
import com.dhanraj.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	
	@Autowired
	private UserService userService;
	
	
	
	// Registration 
	
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody User user){
		
		User saveUser = userService.registerUser(user);
		
		return ResponseEntity.status(HttpStatus.CREATED).body("User Registeration Successfully Done...");
	
	}
	
	
	
	
	// Login 
	
	
	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody LoginRequest loginRequest){
		
		UserDTO loginUser = userService.loginUser(loginRequest.getEmail(), loginRequest.getPassword());
		
		if(loginUser != null) {
			
			return ResponseEntity.status(HttpStatus.OK).body("Login Successfull");
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Invalid email or password");
	}
	
	
	
	
	
}
