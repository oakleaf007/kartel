package com.kartel.identity.service;

import java.util.Locale;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kartel.identity.entity.User;
import com.kartel.identity.repository.UserRepository;
@Service
public class CustomUserDetailsService implements UserDetailsService{
	   private final UserRepository userRepository;

	    public CustomUserDetailsService(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user = userRepository
				.findByEmail(email.trim().toLowerCase(Locale.ROOT))
				.orElseThrow(()->
				new UsernameNotFoundException("Invalid email or password")
						);
		
		
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getEmail())
				.password(user.getHashedPassword())
				.authorities(
						user.getRoles().stream()
						.map(role->new SimpleGrantedAuthority(
								"ROLE_"+role.getName()
								)).toList()
						)
				.disabled(!user.isEnabled())
				.build();
				
	}

}
