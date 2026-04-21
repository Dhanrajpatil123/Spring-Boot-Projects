package com.dhanraj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dhanraj.service.UserService;



@Controller
public class HomeController {
	

	
	
/**
 * we can used @Autowired annotation also and constructor injection also
 * Industry follows the constructor injection
 */
	
	
//	@Autowired
	private UserService userService;
	
	
	// Constructor injection
	
	public HomeController(UserService userService) {
		this.userService = userService;
	}
	
	
	
	
	@RequestMapping("/home")   // / --> means get method automatically
	public String home() {
		
		return "home";   // jsp file name should be match with this 
	}
	
	
	@RequestMapping("/createUser")
	public String registerUser() {
		
		String msg = userService.saveUser();
		System.out.println(msg);
		return "success";     // jsp file name should be match with this 
	}
	

}
