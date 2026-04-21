package com.dhanraj.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserResponse {
	
		private Long id;
	    private String fullName;
	    private String email;
	    private String role;

}
