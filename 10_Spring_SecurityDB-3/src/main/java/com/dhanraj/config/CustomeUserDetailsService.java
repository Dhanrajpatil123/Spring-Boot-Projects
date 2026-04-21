package com.dhanraj.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.dhanraj.entity.Employee;
import com.dhanraj.repository.EmpRepo;

@Component
public class CustomeUserDetailsService implements UserDetailsService{

	
	@Autowired
	private EmpRepo empRepo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		Employee emp = empRepo.findByEmail(email);

		if (emp == null) {
			throw new UsernameNotFoundException("user name not found");
		}
		else {
			return new CustomeUser(emp);
		}
	}

}
