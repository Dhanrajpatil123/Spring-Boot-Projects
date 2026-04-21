package com.dhanraj.service;

import java.util.List;

import com.dhanraj.model.Employee;

public interface EmployeeService {
	
	Employee addEmployee(Employee employee);
	
	void deleteEmployee(int employeeId);
	
	Employee updateEmployee(Integer employeeId, Employee employee);
	
	Employee getEmployeeById(int employeeId);
	
	List<Employee> displayAllEmployee();
	
}
