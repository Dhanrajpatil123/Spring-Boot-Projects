package com.dhanraj.Service;

import com.dhanraj.Entity.User;

public interface UserService {

	public User saveUser(User user);
	
	public void removeSessionMessage();
}
