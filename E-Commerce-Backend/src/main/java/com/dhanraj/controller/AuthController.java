package com.dhanraj.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.DTO.LoginRequest;
import com.dhanraj.DTO.UserRequestDTO; 
import com.dhanraj.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

	private final UserService userService;
	
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@Valid @RequestBody UserRequestDTO dto){
		 
		try {
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(this.userService.registerUser(dto));
			
		} catch (Exception e) { 
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@Valid @RequestBody LoginRequest request){
		
		try {
			return ResponseEntity.status(HttpStatus.ACCEPTED)
					.body(this.userService.loginUser(request));
		} catch (Exception e) {
			return ResponseEntity.notFound().build();
		}
	}
	
}
