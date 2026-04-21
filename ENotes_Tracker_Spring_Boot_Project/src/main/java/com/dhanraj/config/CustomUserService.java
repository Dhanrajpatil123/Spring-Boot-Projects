package com.dhanraj.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.dhanraj.entity.User;
import com.dhanraj.repository.UserRepository;


@Service
public class CustomUserService implements UserDetailsService{
	
	
	@Autowired
	private UserRepository userRepository;
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


		User user = userRepository.findByEmail(username);
		
		
		if (user == null) {
			
			throw new UsernameNotFoundException("username not found");
		}
		else {
			
			return new CustomUser(user);
		}
		
		
//		return null;
	}

}
