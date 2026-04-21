package com.dhanraj.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.dto.UserDTO;
import com.dhanraj.model.User;
import com.dhanraj.repository.UserRepository;
import com.dhanraj.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
	
	
	
	@Autowired
	private UserRepository userRepository;
	
	

	@Override
	public User registerUser(User user) {
		 
		return userRepository.save(user);
	}
	
	

	@Override
	public UserDTO loginUser(String email, String password) {

		Optional<User> userDTOs = userRepository.findByEmail(email);
		
		if(userDTOs.isPresent()) {
			
			User user = userDTOs.get();
			
			if (user.getPassword().equals(password)) {
				
				return mapToDTO(user);
			}
		}
		
		return null;
	}
	
	
	

	@Override
	public List<UserDTO> getAllUsers() {
		
		List<User> allUsers = userRepository.findAll();
		
		return allUsers.stream()
				.map(this::mapToDTO).toList();
	}
	
	
	

	@Override
	public boolean deleteUser(Long userId) { 
		
	 	if (userRepository.existsById(userId)) {
	 		
	 		userRepository.deleteById(userId);
	 		return true;
	 	}
	 	
	 	return false;
	}
	
	
	
	
	@Override
	public UserDTO getUserById(Long userId) {
		
		Optional<User> userDTO = userRepository.findById(userId);
		
		if (userDTO.isPresent()) {
			
			User user = userDTO.get();
			
			return mapToDTO(user);   // convert User to UserDTO
		}
		
		return null;
	}
	
	
	
	
	private UserDTO mapToDTO(User user) {
		
		return UserDTO.builder()
				.id(user.getId())
				.name(user.getName())
				.email(user.getEmail())
				.role(user.getRole())
				.build();
	}



	

	
	
	
}
