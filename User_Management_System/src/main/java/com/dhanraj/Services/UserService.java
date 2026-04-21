package com.dhanraj.Services;

import com.dhanraj.model.UserDetails;


public interface UserService {

	
	public UserDetails createUser(UserDetails user);
	
	
	public boolean checkEmail(String email);
	
	
}
