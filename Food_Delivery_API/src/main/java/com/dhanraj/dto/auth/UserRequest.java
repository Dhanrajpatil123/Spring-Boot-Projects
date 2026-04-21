package com.dhanraj.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class UserRequest {

	@NotBlank(message = "Name is required")
	private String name;
	
	@NotBlank(message = "email is required")
	@Email(message = "invalid email format")
	private String email;
	
	@NotBlank(message = "password is required")
	@Size(min = 4, message = "password must be at least 4 characters")
	private String password;
	
	private String phone;
	
	private String address;
	
}
