package com.dhanraj;
 

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

	
	@GetMapping("/profile")
	public String profile(OAuth2AuthenticationToken token, Model model) {
		
		model.addAttribute("name", token.getPrincipal().getAttribute("name"));
		model.addAttribute("email", token.getPrincipal().getAttribute("email"));
		model.addAttribute("photo", token.getPrincipal().getAttribute("picture"));
		
		return "user_profile";
	}
	
//	@GetMapping("/profile")
//    public String profile(OAuth2AuthenticationToken token, Model model) {
//        Map<String, Object> attributes = token.getPrincipal().getAttributes();
//
//        // Log attributes to debug missing fields
//        System.out.println("OAuth2 Attributes: " + attributes);
//
//        model.addAttribute("name", attributes.get("name"));
//        model.addAttribute("email", attributes.get("email"));
//        model.addAttribute("photo", attributes.get("picture")); // ✅ Ensure 'picture' is used
//
//        return "user_profile";
//	}
	
	
	
	
	@GetMapping("/login")
	public String login() {
		
		return "customelogin";
	}
	
}
