package com.dhanraj.serviceImplementation;
 
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dhanraj.dto.auth.LoginRequest;
import com.dhanraj.dto.auth.UserRequest;
import com.dhanraj.dto.auth.UserResponse;
import com.dhanraj.exception.BadRequestException;
import com.dhanraj.exception.ResourceNotFoundException;
import com.dhanraj.model.User;
import com.dhanraj.repository.UserRepository;
import com.dhanraj.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService{

	private final UserRepository userRepository;
	
	
	@Override
	@Transactional
	public UserResponse register(UserRequest userRequest) {
	
		if(userRepository.existsByEmail(userRequest.getEmail())) {
			
			throw new BadRequestException("Email already registered");
		}
		
		
		User user = User.builder()
				.username(userRequest.getName())
				.email(userRequest.getEmail())
				.passwordHash(userRequest.getPassword())
				.fullName(userRequest.getName())
				.phone(userRequest.getPhone())
				.address(userRequest.getAddress())
				.build();
		
		User saved = userRepository.save(user);
		
		return mapToResponse(saved);
	}

	
	
	@Override
	@Transactional(readOnly = true)
	public UserResponse login(LoginRequest loginRequest) {
		 
		User user = userRepository.findByEmail(loginRequest.getEmail())
							.orElseThrow(() -> new ResourceNotFoundException("User not found with email : " + loginRequest.getEmail()));
									
		
		if (!loginRequest.getPassword().equals(user.getPasswordHash())) {
			
			throw new BadRequestException("Invalid credentials");
		}
		
		return mapToResponse(user);
		
	}
	
	
	
	private UserResponse mapToResponse(User user) {
		return new UserResponse(user.getId(), user.getFullName(), user.getEmail(), user.getPhone(), user.getAddress());
	}

	
	
}
