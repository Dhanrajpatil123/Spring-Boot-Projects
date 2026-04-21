package com.onlyjavatech.dhanraj;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class TestControler {
	
	@RequestMapping("/test")
	public String firstHandler() {
		
		return "Just for Testing";
	}

}
