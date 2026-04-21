package com.dhanraj.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.exception.NotFoundException;
import com.dhanraj.model.Employee;
import com.dhanraj.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employee")
public class EmployeeController {

	private final EmployeeService employeeService;
	
	
	
	@PostMapping("/save")
	public ResponseEntity<?> saveEmployee(@RequestBody @Valid Employee employee){
		
		try {
			return ResponseEntity.ok(this.employeeService.addEmployee(employee));
		}
		catch(Exception e) {
			return ResponseEntity.internalServerError().body(Map.of("error : ", e.getMessage()));
		}
	} 
	
	
	@DeleteMapping("{employeeId}")
	public ResponseEntity<?> deleteEmployee(@PathVariable(name = "employeeId") int empId){
		
		try {
			
			this.employeeService.deleteEmployee(empId);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Data Deleted Successfully...");
		}
		catch(NotFoundException e) { 
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.NOT_FOUND);
		}
		catch(Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	
	
	@GetMapping("{employeeId}")
	public ResponseEntity<?> getEmployeeById(@PathVariable(name = "employeeId") int empId){
		
		try {
			Employee employee = this.employeeService.getEmployeeById(empId);
			
			return ResponseEntity.ok(HttpStatus.FOUND);
		}
		catch (NotFoundException e) {
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.NOT_FOUND);
		}
		catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	
}
