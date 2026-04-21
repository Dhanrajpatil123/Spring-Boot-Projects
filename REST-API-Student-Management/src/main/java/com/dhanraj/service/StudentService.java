package com.dhanraj.service;


import java.util.List;
import java.util.Optional;

import com.dhanraj.model.Student;
 

public interface StudentService {

	Student addStudent(Student student);
	
	void deleteStudent(long studentId);
	
	Student updateStudent(long studentId, Student student);
	
	Student getStudentById(long studentId);
	
	List<Student> displayAllStudents();
	
}
