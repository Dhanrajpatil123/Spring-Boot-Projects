package com.dhanraj.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.model.UserDetails;
import com.dhanraj.repository.UserRepository;


@Service
public class UserServiceImplementation implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	
	@Override
	public UserDetails createUser(UserDetails user) {
		
		return userRepository.save(user);
	}


	@Override
	public boolean checkEmail(String email) {
		
		return userRepository.existsByEmail(email);
	}

}
