package com.dhanraj.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.dto.UserDTO;
import com.dhanraj.error.ErrorResponse;
import com.dhanraj.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

	
	private final UserService userService;
	
	
	
	// --------------- User Management ----------------
	
	// http://localhost:8080/api/admin/all
	
	@GetMapping("/all")
	public ResponseEntity<List<UserDTO>> getAllUsers(){
		
		List<UserDTO> allUsers = userService.getAllUsers();
		
		return ResponseEntity.ok(allUsers);
	}
	
	
	
	// http://localhost:8080/api/admin/id
	
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getUserById(@PathVariable Long id){
		
		UserDTO user = userService.getUserById(id);
		
		if (user != null) {
			return ResponseEntity.ok(user);
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found");
	}
	
	
	
	// http://localhost:8080/api/admin/id
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<?> deleteUserById(@PathVariable Long userId){
		
		if (userService.deleteUser(userId)) {
			
			return ResponseEntity.status(HttpStatus.NO_CONTENT)
					.body("No Content...Successfully Deleted");
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body("User not found with ID: " + userId);

	}
	
	
	
		
		
}





