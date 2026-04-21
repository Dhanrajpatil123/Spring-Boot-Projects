package com.dhanraj.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.dto.EmployeeDTO;
import com.dhanraj.model.Employee;
import com.dhanraj.repository.EmployeeRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class EmployeeServiceImplementation implements EmployeeService{
	
	
	@Autowired
	private EmployeeRepository employeeRepository;

	

	@Override
	public Employee addEmployee(Employee employee) {
		 
		return employeeRepository.save(employee);
	}

	
	
	@Override
	public List<EmployeeDTO> getAllEmployees() {
		
		List<Employee> employees = employeeRepository.findAll();
		 
		return employees.stream()
					.map(emp -> new EmployeeDTO(emp.getName(), emp.getEmail())).toList();
	}
	
	
	
	@Override
	public Employee updateEmployee(int id, Employee employee) {
		
		Employee updatedEmployee = employeeRepository.findById(id)
						.orElseThrow(	() -> 
							new EntityNotFoundException("Employee Not Found Exception : " + id));
		
		updatedEmployee.setName(employee.getName());
		updatedEmployee.setEmail(employee.getEmail());
		updatedEmployee.setPassword(employee.getPassword());
		
		return employeeRepository.save(updatedEmployee);
	}
	
	

	@Override
	public boolean deleteEmployeeById(int id) {
		
//		Optional<Employee> employee = employeeRepository.findById(id);
		
		if (employeeRepository.existsById(id)) {
			
			employeeRepository.deleteById(id);
			
			return true;
		}
		
		return false;
	}

	
	
	
}
