package com.dhanraj.service;

import com.dhanraj.model.User;

public interface UserService {
	
	User saveUser(User user);
	
	boolean validateUser(String email, String password);
	
	boolean existsByEmail(String email);
	
}


