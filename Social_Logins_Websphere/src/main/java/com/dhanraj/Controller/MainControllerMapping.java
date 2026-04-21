package com.dhanraj.Controller;
 
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class MainControllerMapping {

	
	@RequestMapping("/")
	public String home() {
		return "homePage";
	}
	
	
	@RequestMapping("/user")
	public String user() {
		return "";
	}
	
	
	
	@GetMapping("/profile")
	public String profile(OAuth2AuthenticationToken token, Model model) {
		
		model.addAttribute("name", token.getPrincipal().getAttribute("name"));
		model.addAttribute("email", token.getPrincipal().getAttribute("email"));
		model.addAttribute("photo", token.getPrincipal().getAttribute("picture"));
		
		return "userProfile";
	} 
	
	
	
	
	@GetMapping("/login")
	public String login() {
		
		return "customeloginpage";
	}
	
	@GetMapping("/registrationPage")
	public String registrationPage() {
		return "registrationPage";
	}
	
	
	
}
