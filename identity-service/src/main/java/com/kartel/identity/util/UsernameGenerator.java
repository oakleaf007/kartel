package com.kartel.identity.util;

import org.springframework.stereotype.Component;

@Component
public class UsernameGenerator {
	
	public String generateUsername(String email) {
		
		
	
		if(email == null || !email.contains("@")) {
			throw new RuntimeException(" Email is missing");
			
		}
		int endIndex = email.indexOf('@');
		
		
		return  email.substring(0,endIndex);
		
	}

}
