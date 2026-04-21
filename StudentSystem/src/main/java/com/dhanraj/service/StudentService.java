package com.dhanraj.service;

import java.util.List;

import com.dhanraj.model.Student;

public interface StudentService {
		
	public Student saveStudent(Student student);
	
	public List<Student> getAllStudents();
}
