package com.dhanraj.controller;

import java.util.Map;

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

import com.dhanraj.Exception.NotFoundException;
import com.dhanraj.model.Student;
import com.dhanraj.service.StudentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

	
	private final StudentService studentService;
	
	
	@PostMapping("/addStudent")
	public ResponseEntity<?> addStudent(@RequestBody @Valid Student student){
		
		try {
			
			return ResponseEntity.ok(this.studentService.addStudent(student));
		}
		catch (Exception e) {
			
			return ResponseEntity.internalServerError().body(Map.of("error : ", e.getMessage()));
		}
	} 
	
	
	
	
	@DeleteMapping("{studentId}")
	public ResponseEntity<?> deleteStudent(@PathVariable(name = "studentId") long studentId){
		
		try {
			
			this.studentService.deleteStudent(studentId);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Deleted...");
		} 
		catch (NotFoundException e) {
			
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.NOT_FOUND);
		}
		catch (Exception e) {
		
			return ResponseEntity.badRequest().body(e.getMessage());
		}
		 
	}
	
	 
	
	 
	@GetMapping
	public ResponseEntity<?> getAllStudents(){
		
		try {
			
			return ResponseEntity.ok(this.studentService.displayAllStudents());
		} 
		catch (NotFoundException e) {
			
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.NO_CONTENT);
		}
		catch (Exception e) {
			 
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	
	
	
	@GetMapping("/{studentId}")
	public ResponseEntity<?> getStudentById(@PathVariable(name = "studentId") long studentId){
		
		try {
			
			Student student = studentService.getStudentById(studentId);
			return ResponseEntity.ok(student);
			
		} catch (NotFoundException e) {
			
			return new ResponseEntity<>(Map.of("message", e.getMessage()), HttpStatus.NOT_FOUND);
		}
		catch (Exception e) {
			
			return ResponseEntity.internalServerError().body(e.getMessage());
		}
		
	}
	 
	
	
	
	@PutMapping("/{studentId}")
	public ResponseEntity<?> updateStudent(@PathVariable long studentId, @RequestBody @Valid Student student){
		
		
		try {
			
			if (studentId != student.getId()) {
				
				return ResponseEntity.badRequest().body(Map.of("Message : ", "The Id in the path and body are not same"));
			}
			
			Student updatedStudent = this.studentService.updateStudent(studentId, student);
			
			return ResponseEntity.status(HttpStatus.OK).body("Updated Successfully..." + updatedStudent.toString());
			
		} 
		catch (NotFoundException e) {
			
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.NOT_FOUND);
		}
		catch (Exception e) {
			 
			return ResponseEntity.badRequest().body(e.getMessage());
		} 
		
	}
	
	
	
	
	
	
}
