package com.dhanraj.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.dhanraj.entity.User;
import com.dhanraj.service.UserService;

import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	
	@Autowired
	private UserService userService;
	
	
	@GetMapping("/")
	public String index() {
		
		return "index";
	}
	
	
	@GetMapping("/signin")
	public String login() {
		return "login";
	}
	
	
	@GetMapping("/registration")
	public String regestration() {
		return "registration";
	}
	
	
	
	@PostMapping("/saveUser")
	public String saveUser(@ModelAttribute User user, HttpSession session) {

		boolean f = userService.existEmailCheck(user.getEmail());
		
		if (f) {
			
			session.setAttribute("msg", "Email already exist");
		}
		else {
			User saveUser = userService.saveUser(user);
			
			if (saveUser != null) {
				session.setAttribute("msg", "Register Successfully");
			}
			else {
				session.setAttribute("msg", "Something went wrong");
			}
		}
		
		
		
		return "redirect:/registration";
	}
	
	
//	@GetMapping("/view_notes")
//	public String view_notes() {
//		return "view_notes";
//	}
//	
//	
//	@GetMapping("/add_notes")
//	public String add_notes() {
//		return "add_notes";
//	}
//	
//	
//	@GetMapping("/edit_notes")
//	public String edit_notes() {
//		return "edit_notes";
//	}
	
	
	
//	@GetMapping("/base")
//	public String base() {
//		return "base";
//	}
	
	
}
