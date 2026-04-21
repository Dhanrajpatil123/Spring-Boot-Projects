package com.dhanraj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
	
}
