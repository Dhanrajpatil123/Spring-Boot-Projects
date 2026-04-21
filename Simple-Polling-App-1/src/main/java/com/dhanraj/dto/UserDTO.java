package com.dhanraj.dto;

import com.dhanraj.enums.UserRoll;

import lombok.Data;

@Data
public class UserDTO {

	private Long id;
	
	private String email;
	
	private String password;
	
	private String fistName;
	
	private String lastName;
	
	private UserRoll userRoll;
}
