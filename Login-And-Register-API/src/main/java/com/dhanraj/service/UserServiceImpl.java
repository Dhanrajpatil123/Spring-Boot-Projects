package com.dhanraj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.model.User;
import com.dhanraj.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{

	
	@Autowired
	private UserRepository userRepository;
	
	
	@Override
	public User saveUser(User user) { 
		
		return userRepository.save(user);
	}

	
	
	@Override
	public boolean validateUser(String email, String password) { 
		
		User user = userRepository.findByEmail(email);
		
		return user != null && user.getPassword().equals(password);
	}



	@Override
	public boolean existsByEmail(String email) {
		 
		return userRepository.existsByEmail(email);
		
	}



	

	
	
	
}
