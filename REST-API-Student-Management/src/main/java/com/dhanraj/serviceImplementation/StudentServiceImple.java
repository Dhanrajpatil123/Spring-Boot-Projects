package com.dhanraj.serviceImplementation;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.dhanraj.Exception.NotFoundException;
import com.dhanraj.model.Student;
import com.dhanraj.repository.StudentRepository;
import com.dhanraj.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImple implements StudentService{
	
	
	private final StudentRepository studentRepository;
	
	

	@Override
	public Student addStudent(Student student) {
		
		return this.studentRepository.save(student);
	}
	
	

	@Override
	public void deleteStudent(long studentId) {
		
		this.studentRepository.deleteById(studentId);;
	}
	
	
	

	@Override
	public Student updateStudent(long studentId, Student updateStudent) {
		
		Student studentExits = this.studentRepository.findById(studentId)
										.orElseThrow(() -> new RuntimeException("Student Not Found"));
		
		if(studentExits != null) {
			studentExits.setFirstName(updateStudent.getFirstName());
			studentExits.setLastName(updateStudent.getLastName());
			
			return this.studentRepository.save(studentExits);
		}
		
		return null;
	}

	
	
	@Override
	public Student getStudentById(long studentId) {
		
		Optional<Student> optionalValue = this.studentRepository.findById(studentId);
		
		return optionalValue.orElseThrow(() -> new NotFoundException("Student with Id : " + studentId + " Was Not Found"));
	}

	


	@Override
	public List<Student> displayAllStudents() {
		
		return this.studentRepository.findAll();
	}
	
	
	

}
