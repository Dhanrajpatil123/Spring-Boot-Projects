package com.dhanraj.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserResponse {

	
	private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;
	
}
