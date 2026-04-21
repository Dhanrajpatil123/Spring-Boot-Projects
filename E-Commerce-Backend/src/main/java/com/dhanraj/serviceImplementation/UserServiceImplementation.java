package com.dhanraj.serviceImplementation;

import org.springframework.stereotype.Service;

import com.dhanraj.DTO.LoginRequest;
import com.dhanraj.DTO.UserRequestDTO;
import com.dhanraj.DTO.UserResponseDTO;
import com.dhanraj.model.User;
import com.dhanraj.repository.UserRepository;
import com.dhanraj.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService{
	
	
	private final UserRepository userRepository;

	
	@Override
	public UserResponseDTO registerUser(UserRequestDTO userRequestDTO) {
		
		if(this.userRepository.findByEmail(userRequestDTO.getEmail()).isPresent())
			throw new RuntimeException("Email is already register");
		
		
		User user = new User();
		user.setName(userRequestDTO.getName());
		user.setEmail(userRequestDTO.getEmail());
		user.setPassword(userRequestDTO.getPassword());
		
		User saveUser = this.userRepository.save(user);
		
//		return new UserResponseDTO(
//					saveUser.getId(),
//					saveUser.getName(),
//					saveUser.getEmail()
//				);
		
		return mapToDTO(saveUser);
	}

	
	
	@Override
	public String loginUser(LoginRequest loginRequest) {
		
		User user = this.userRepository.findByEmail(loginRequest.getEmail())
				.orElseThrow(() -> new RuntimeException("User not found"));
		
		if (user != null && user.getPassword().equals(loginRequest.getPassword()))
			return "Login Successfull...";
		
		return "Invalid Credentials...";
	}
	
	
	
	private UserResponseDTO mapToDTO(User dto) {
		
		UserResponseDTO user = new UserResponseDTO();
		
		user.setId(dto.getId());
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		
		
		return user;
	}
	 

}
