package com.dhanraj.Controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.dhanraj.Entity.User;
import com.dhanraj.Repository.UserRepo;
import com.dhanraj.Service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	@Autowired
    private UserService userService; // Inject UserService instance

	
	@Autowired
	private UserRepo userRepo;
	
	
	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	@GetMapping("/user/home")
	public String home() {
		return "home";
	}
	
	
	@GetMapping("/register")
	public String register() {
		return "register";
	}
	
	
	@GetMapping("/login")
	public String login() {
		return "login";
	}
	
	
	@GetMapping("/user/profile")
	public String profile(Principal p) {
		String email = p.getName();
		
		return "profile";
	}
	
	
	
	
	
	@PostMapping("/saveUser")
	public String saveUser(@ModelAttribute User user, HttpSession httpSession) {
		
		User u = userService.saveUser(user);
		
		if (u != null) {
//			System.out.println("save successfully");
			httpSession.setAttribute("msg", "Register Successfully");
		}
		else {
//			System.out.println("error in server.");
			httpSession.setAttribute("msg", "Something went wrong");
		}
		
//		return "login";
		return "redirect:/register";
	}
	
}
