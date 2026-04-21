package com.dhanraj.service;

import java.util.List;

import com.dhanraj.dto.EmployeeDTO;
import com.dhanraj.model.Employee;

public interface EmployeeService {

	
	Employee addEmployee(Employee employee);

	List<EmployeeDTO> getAllEmployees();
	
	Employee updateEmployee(int id, Employee employee);
	
	boolean deleteEmployeeById(int id);
	

}
