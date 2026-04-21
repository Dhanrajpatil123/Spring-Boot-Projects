package com.dhanraj.Controller;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class MyController {

	@GetMapping("/about")
	public String about(Model model) { 
		
		model.addAttribute("name", "Dhanraj");
		model.addAttribute("currentDate", new Date());
		return "about";
		// about.html
	}
	
	
	
	@GetMapping("/iterate")
	public String iterate(Model model) {
		
		List<String> list = List.of("alice", "Bob", "newton", "John");
		
		model.addAttribute("name", list);
		
		return "iterate";
	}
	
	
	
	// handler for conditional
	
	@GetMapping("/conditional")
	public String condition(Model model) {
		
		model.addAttribute("isActive", true);
		
		model.addAttribute("gender", "F");
		
		List<Integer> list = List.of(2, 1, 3, 4, 54, 43, 32); 
		
		model.addAttribute("mylist", list);
		
		return "conditional";
	}
	
	
	
	
	// handler for including fragment
	
	@GetMapping("/service")
	public String Services() {
		
		return "service";
	}
	
	
}
























