package com.dhanraj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.DTO.LoginRequest;
import com.dhanraj.model.User;
import com.dhanraj.repository.UserRepository;
import com.dhanraj.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

	
	@Autowired
	private UserService userService;
	 
	
	 
	
	// http://localhost:8080/auth/register
	
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@RequestBody User user){
		
		
		try {
			
			// check if user already exist by email id
			
			if( userService.existsByEmail 	(user.getEmail())) {
				
				return ResponseEntity.status(HttpStatus.CONFLICT)
						.body("User with this email already exist");
			}
			
			userService.saveUser(user);
			
			return ResponseEntity.ok("User Register Successfully");
			
		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Something went wrong " + e.getMessage());
		}
		
		

		
	}
	
	
	
	
	// http://localhost:8080/auth/login
	
	@PostMapping("/login")
	public ResponseEntity<String> loginUser(@RequestBody LoginRequest loginRequest){
		
	    boolean isValid = userService.validateUser(loginRequest.getEmail(), loginRequest.getPassword());
		
	    if (isValid) {
			return ResponseEntity.ok("Login Successfully");
		}
	    
	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Username and password");
	    
	    

	}
	
	
	
	
}
