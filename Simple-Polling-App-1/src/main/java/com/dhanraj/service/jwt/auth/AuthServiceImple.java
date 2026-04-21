package com.dhanraj.service.jwt.auth;

import org.springframework.stereotype.Service;

import com.dhanraj.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImple implements AuthService{
	
	
	private UserRepository userRepository;

	
	@Override
	public boolean hasUserWithEmail(String email) {
		 
		return userRepository.findFirstByEmail(email).isPresent();
	}
	
	

}
