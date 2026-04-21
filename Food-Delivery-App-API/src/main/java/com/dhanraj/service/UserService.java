package com.dhanraj.service;

import java.util.List;

import com.dhanraj.dto.UserDTO;
import com.dhanraj.model.User;

public interface UserService {

	
	User registerUser(User user);
	
	UserDTO loginUser(String email, String password);
	
	List<UserDTO> getAllUsers();
	
	boolean deleteUser(Long userId);
	
	UserDTO getUserById(Long userId);
	
}
