package com.kartel.identity.service;

import com.kartel.identity.DTO.LoginRequest;
import com.kartel.identity.DTO.LoginResponse;
import com.kartel.identity.DTO.RegisterRequestDTO;

public interface AuthService {
	public void register(RegisterRequestDTO request);
	
	public LoginResponse login(LoginRequest request);
}
