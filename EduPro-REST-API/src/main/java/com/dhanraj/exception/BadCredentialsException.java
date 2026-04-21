package com.dhanraj.exception;

@SuppressWarnings("serial")
public class BadCredentialsException extends RuntimeException{

	public BadCredentialsException(String message) {
		super(message);
	}
	
}
