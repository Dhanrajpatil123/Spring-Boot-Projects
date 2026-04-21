package com.dhanraj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping; 

@Controller
public class HomeController {

	
//	@RequestMapping(method = RequestMethod.GET, value = "/" --> aprat from these we can write as below
	
	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	
	@GetMapping("/about")
	public String about() {
		return "about";
	}
	
	
	@GetMapping("/profile")
	public String profile() {
		return "profile";
	}
	
	
	
	@GetMapping("/signin")
	public String signin() {
		return "login";
	}
	
	
	@GetMapping("/invalid")
	public String invalid() {
		return "error";
	}
	
	
	
}





