package com.dhanraj.service;

import com.dhanraj.entity.User;

public interface UserService {
	
	public User saveUser(User user);

	public boolean existEmailCheck(String email);
}
