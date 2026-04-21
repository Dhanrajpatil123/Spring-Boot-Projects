package com.dhanraj.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Home_Controller {

	@RequestMapping("/home")
	public String home() {
		System.out.println("This is home page");
		return "home";
	}
	
	
	@RequestMapping("/contact")
	public String contact() {
		return "contact";
	}
	
	
}
