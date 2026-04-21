package com.dhanraj.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.dto.EmployeeDTO;
import com.dhanraj.model.Employee;
import com.dhanraj.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	
	@Autowired
	private EmployeeService employeeService;
	
	
	
	@PostMapping
	public ResponseEntity<Employee> addEmployee(@Valid @RequestBody Employee employee){
		
		Employee newEmployee = employeeService.addEmployee(employee);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(newEmployee);
	}
	
	
	
	@GetMapping
	public ResponseEntity<List<EmployeeDTO>> getAllEmployees(){
		
		List<EmployeeDTO> employees = employeeService.getAllEmployees();
		
		return ResponseEntity.ok(employees);
	}
	
	
	
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody Employee employee){
		
		Employee updatedEmployee = employeeService.updateEmployee(id, employee);
		
		return ResponseEntity.ok(updatedEmployee);
	}
	
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteEmployeeById(@PathVariable int id){
		
		boolean deleted = employeeService.deleteEmployeeById(id);
		
		if (deleted) {
			
			return ResponseEntity.ok("Employee deleted successfully!");
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found with id: " + id);
		
	}
	
	
	
	
}
