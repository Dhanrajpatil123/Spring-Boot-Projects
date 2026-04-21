package com.dhanraj.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.dto.LoginRequest;
import com.dhanraj.dto.UserDTO;
import com.dhanraj.error.ErrorResponse;
import com.dhanraj.model.User;
import com.dhanraj.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	
	@Autowired
	private UserService userService;
	
	 
	
	// http://localhost:8080/api/users/all
	
	@GetMapping("/all")
	public ResponseEntity<List<UserDTO>> getAllUsers(){
		
		List<UserDTO> allUsers = userService.getAllUsers();
		
		return ResponseEntity.ok(allUsers);
	}
	
	
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getUserById(@PathVariable Long id){
		
		UserDTO userDTO = userService.getUserById(id);
		
		if (userDTO != null) {
			return ResponseEntity.ok(userDTO);
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found");
	}
	
	
	
 
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<?> deleteUser(@PathVariable Long userId){
		
		if (userService.deleteUser(userId)) {
			
			return ResponseEntity.status(HttpStatus.NO_CONTENT)
					.body(new ErrorResponse("No Content...Successfully Deleted"));
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body("User not found with ID: " + userId);
	}
	
	
	
	
	
	
}
