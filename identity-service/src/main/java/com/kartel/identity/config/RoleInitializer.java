package com.kartel.identity.config;

import java.util.List;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.kartel.identity.entity.Role;
import com.kartel.identity.repository.RoleRepository;

@Configuration
public class RoleInitializer {

	@Bean
	ApplicationRunner initializeRoles(RoleRepository roleRepo) {
		
		return args->{
			List<String> defaultRoles = List.of(
					"CUSTOMER", "VENDOR", "ADMIN"
					);
			for (String roleName: defaultRoles) {
				if(!roleRepo.existsByName(roleName)) {
					Role role = new Role(roleName);
					
					roleRepo.save(role);
					System.out.println(roleName);
				}
			}
			
		};
		
		
		
	}
	
}
