package com.dhanraj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

}
