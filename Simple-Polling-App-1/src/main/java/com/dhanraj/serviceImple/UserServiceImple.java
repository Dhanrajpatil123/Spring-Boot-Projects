package com.dhanraj.serviceImple;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.dhanraj.repository.UserRepository;
import com.dhanraj.service.jwt.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImple implements UserService{
	
	
	
	private final UserRepository userRepository;
	
	
	@Override
	public UserDetailsService userDetailsService() {
		
		return new UserDetailsService() {
			
			@Override
			public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
				
				return userRepository.findFirstByEmail(email)
						.orElseThrow(() -> new UsernameNotFoundException("User not found"));
			}
		};
	}

	
	
}
