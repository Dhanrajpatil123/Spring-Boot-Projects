package com.dhanraj.serviceImplementation;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.dhanraj.dto.LoginRequest;
import com.dhanraj.dto.RegisterRequest;
import com.dhanraj.dto.UserResponse;
import com.dhanraj.exception.BadCredentialsException;
import com.dhanraj.exception.UserFoundException;
import com.dhanraj.model.User;
import com.dhanraj.repository.UserRepository;
import com.dhanraj.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl  implements UserService{
	
	
	private final UserRepository userRepository;
	
	
	// ----------------------- Registration -----------------------

	@Override
	public UserResponse registerUser(RegisterRequest registerRequest) {
		
		Optional<User> existingUser = this.userRepository.findByEmail(registerRequest.getEmail());
		
		if (existingUser.isPresent()) {
			
			throw new UserFoundException("User already exists with this email");
		}
		
		
		User user = new User();
		
		user.setFullName(registerRequest.getFullName());
		user.setEmail(registerRequest.getEmail());
		user.setPassword(registerRequest.getPassword());
		user.setRole(registerRequest.getRole());
		
		
		this.userRepository.save(user);
		
		return this.mapToUserResponse(user);
	}

	
	
	// ----------------------- Login -----------------------
	
	@Override
	public UserResponse loginUser(LoginRequest loginRequest) {
		
		User user = this.userRepository.findByEmail(loginRequest.getEmail())
											.orElseThrow(() -> new BadCredentialsException("Invalid email or password"));
		
		
		if( ! user.getPassword().equals(loginRequest.getPassword())) {
			
			throw new BadCredentialsException("Invalid email or password");
		}
		
		return this.mapToUserResponse(user);
	} 
	
	
	
	
	private UserResponse mapToUserResponse(User user) {
		
		UserResponse userResponse = new UserResponse();
		
		userResponse.setId(user.getId());
		userResponse.setFullName(user.getFullName());
		userResponse.setEmail(user.getEmail());
		userResponse.setRole(user.getRole());
		
		return userResponse;
	}
	
	
	

}
