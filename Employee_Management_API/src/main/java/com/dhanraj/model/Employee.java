package com.dhanraj.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Employee")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Employee_Id")
	private Integer id;
	
	@Column(name = "Employee_name", nullable = false)
	@NotBlank(message = "name must not be null")
	private String name;
	
	@Column(name = "Employee_email", nullable = false, unique = true)
	@NotBlank(message = "email must not be null")
	private String email;
	
	@Column(name = "Employee_password", nullable = false)
	@NotBlank(message = "password must not be null")
	private String password;
	
	@Column(name = "Employee_address", nullable = false)
	private String address;
	
}
