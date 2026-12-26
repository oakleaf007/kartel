package com.kartel.identity.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmailAlreadyExistException.class)
	public ResponseEntity<?> handleRegisterException(
			EmailAlreadyExistException ex
			){
		
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body(ex.getMessage());
		
	}
	
}
