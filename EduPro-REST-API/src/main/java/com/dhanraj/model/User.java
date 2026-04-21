package com.dhanraj.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@RequiredArgsConstructor
@Table(name = "user")
@Getter
@Setter
public class User {

	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "fullName", nullable = false)
	@NotBlank
	private String fullName;
	
	
	@Column(name = "email", nullable = false)
	@NotBlank
	private String email;
	
	
	@Column(name = "password", nullable = false)
	@NotBlank
	private String password;
	
	
	@Column(name = "role", nullable = false)
	@NotBlank
	private String role;
	
}
