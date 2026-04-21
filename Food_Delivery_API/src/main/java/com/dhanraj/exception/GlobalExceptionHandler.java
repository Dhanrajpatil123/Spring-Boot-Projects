package com.dhanraj.exception;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<Map<String, Object>> handleBadRequest(BadRequestException badRequestException){
		
		return buildResponse(HttpStatus.BAD_REQUEST,  badRequestException.getMessage());
	}
	
	
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException exception){
		return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage());
	}
	
	
	public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException exception){
		
		 Map<String, Object> body = new LinkedHashMap<>();
		 
		 body.put("status", HttpStatus.BAD_REQUEST.value());
		 body.put("timestamp", LocalDateTime.now());
	     body.put("message", "Validation failed");
	     
	     Map<String, String> errors = new HashMap<>();
	     exception.getBindingResult().getFieldErrors().forEach(err ->
         errors.put(err.getField(), err.getDefaultMessage()));
	    
	     body.put("errors", errors);

	     return ResponseEntity.badRequest().body(body);
	}
	
	
	 
	private ResponseEntity<Map<String, Object>> buildResponse(HttpStatus status, String message){
		
		Map<String, Object> body = new LinkedHashMap<>();
		
		body.put("Status", status.value());
		body.put("Timestamp", LocalDate.now());
		body.put("message", message);
		
		return ResponseEntity.status(status).body(body);
	}
	
}
