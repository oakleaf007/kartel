package com.kartel.identity.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kartel.identity.DTO.LoginRequest;
import com.kartel.identity.DTO.LoginResponse;
import com.kartel.identity.DTO.RegisterRequestDTO;
import com.kartel.identity.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	
	private final AuthService authService;
	
	
	
	public AuthController(AuthService authService) {
		super();
		this.authService = authService;
	}



	@PostMapping("/register")
	public ResponseEntity<?> register(
			@RequestBody
			RegisterRequestDTO request
			){
		authService.register(request);
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body("Registration successfull");
		
	}
	@PostMapping("/login")
	public ResponseEntity<?> login(
			@RequestBody
			LoginRequest request
			){
		LoginResponse res = authService.login(request);
		
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(res);
	}

}
