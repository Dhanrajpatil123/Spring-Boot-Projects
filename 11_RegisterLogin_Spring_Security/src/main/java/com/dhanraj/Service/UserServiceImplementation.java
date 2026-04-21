package com.dhanraj.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.dhanraj.Entity.User;
import com.dhanraj.Repository.UserRepo;

import jakarta.servlet.http.HttpSession;

@Service
public class UserServiceImplementation implements UserService{

	@Autowired
	private UserRepo userRepo;
	
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Override
	public User saveUser(User user) {
		
	 	String password = passwordEncoder.encode(user.getPassword());
		user.setPassword(password);
		user.setRole("ROLE_USER");
		User newuser = userRepo.save(user);
		
		return newuser;
	}

	@Override
	public void removeSessionMessage() {
		 
		HttpSession session = ((ServletRequestAttributes)(RequestContextHolder.getRequestAttributes())).getRequest().getSession(false);
		
		session.removeAttribute("msg");
	}
	
	
	
	
	
}
