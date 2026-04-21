package com.dhanraj.serviceImplementation;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.dhanraj.exception.NotFoundException;
import com.dhanraj.model.Employee;
import com.dhanraj.repository.EmployeeRepository;
import com.dhanraj.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImplementation implements EmployeeService{

	
	private final EmployeeRepository employeeRepository;
	
	
	@Override
	public Employee addEmployee(Employee employee) {
		
		return this.employeeRepository.save(employee);
	}
	

	@Override
	public void deleteEmployee(int employeeId) {
		
		this.employeeRepository.deleteById(employeeId);
	}
	

	@Override
	public Employee updateEmployee(Integer employeeId, Employee updateEmployee) {
		
		Employee employeeExists = this.employeeRepository.findById(updateEmployee.getId())
				.orElseThrow(() -> new RuntimeException("Record not found"));
		
		if(employeeExists != null) {
			employeeExists.setName(updateEmployee.getName());
			employeeExists.setEmail(updateEmployee.getEmail());
			employeeExists.setPassword(updateEmployee.getPassword());
			employeeExists.setAddress(updateEmployee.getAddress());
			
			return this.employeeRepository.save(employeeExists);
		}
		
		return null;
	}
	

	@Override
	public Employee getEmployeeById(int employeeId) {

//		Optional<Employee> data = this.employeeRepository.findById(employeeId);
		
		return this.employeeRepository.findById(employeeId)
				.orElseThrow(() -> new NotFoundException("Record Not Found...Id : " + employeeId));
	}
	

	@Override
	public List<Employee> displayAllEmployee() {
		 
		return null;
	}

}
