package com.dhanraj.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.dhanraj.Services.UserService;
import com.dhanraj.model.UserDetails;

@Controller
public class HomeController {
	
	
	@Autowired
	private UserService userService;

	
	@GetMapping("/")
	public String index() {
		
		return "index";
	}
	
	
	
	@GetMapping("/login")
	public String login() {
		
		return "login";
	}
	
	
	
	@GetMapping("/registeration")
	public String registeration() {
		
		return "registeration";
	}
	
	
	
	@PostMapping("/createUser")
	public String createUser(@ModelAttribute UserDetails user) {
		
//		System.out.println(user);
		
		
		Boolean f = userService.checkEmail(user.getEmail());
		
		
		
		if (f) {
			System.out.println("mail is already exist");
		}
		else {
			
			UserDetails userDetails = userService.createUser(user);
			
			if (userDetails != null) {
				System.out.println("Register successfully");
			}
			else {
				System.out.println("something went wrong");
			}
			
		}
		
		
		
		return "redirect:/registeration";
	}
	
}
