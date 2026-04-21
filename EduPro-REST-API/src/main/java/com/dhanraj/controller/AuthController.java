package com.dhanraj.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.dto.LoginRequest;
import com.dhanraj.dto.RegisterRequest;
import com.dhanraj.dto.UserResponse;
import com.dhanraj.exception.BadCredentialsException;
import com.dhanraj.exception.UserFoundException; 
import com.dhanraj.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

	
	private final UserService userService;
	
	
	
	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody RegisterRequest registerRequest){
		
		try {
			
			UserResponse user = this.userService.registerUser(registerRequest);
			return ResponseEntity.status(HttpStatus.CREATED).body("Registration Successfull...");
		} 
		catch (UserFoundException e) {
			
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.BAD_REQUEST);
		}
		catch (Exception e) {
			
			return ResponseEntity.badRequest().body(e.getMessage());
		}
		
	}
	
	
	
	
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
	
		try {
			
			UserResponse user = this.userService.loginUser(loginRequest);
			return ResponseEntity.ok("Login Successfully...");
		} 
		catch (BadCredentialsException e) {
			
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.NOT_FOUND);
		}
		catch (Exception e) {
			
			return ResponseEntity.notFound().build();
		}
	}
	
	
	
	
	
}
