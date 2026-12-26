package com.kartel.identity.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RegisterRequestDTO {
	
	@NotBlank(message="email is required")
	String email;
	
	
	
	@NotBlank(message="Password is required")
	@Size(min=8, max=72)
	String password;
	



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	
	
	
	

	
	

}
