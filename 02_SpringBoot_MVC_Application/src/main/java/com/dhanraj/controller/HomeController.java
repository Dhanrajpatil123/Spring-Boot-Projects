package com.dhanraj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

	
	@RequestMapping("/home")
	public String homep() {
		System.out.println("this is home page");
		return "homep";
	}
	
	
	
	@RequestMapping("/contact")
	public String contact() {
		System.out.println("this is home page");
		return "contact";
	}
	
}
