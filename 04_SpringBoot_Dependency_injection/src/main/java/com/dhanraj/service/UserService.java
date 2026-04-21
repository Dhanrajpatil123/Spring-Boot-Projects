package com.dhanraj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.dhanraj.repository.UserDao;

@Controller    // here we can used @Service annotation also
public class UserService {
	
	@Autowired
	private UserDao userDao;
	
	
	public String saveUser() {
		
		boolean f = userDao.save();
		
		if(f) {
			return "Register success";
		}
		return "Server error";
	}

}
 