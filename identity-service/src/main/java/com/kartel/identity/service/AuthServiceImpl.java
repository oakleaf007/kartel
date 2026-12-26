package com.kartel.identity.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kartel.identity.DTO.LoginRequest;
import com.kartel.identity.DTO.LoginResponse;
import com.kartel.identity.DTO.RegisterRequestDTO;
import com.kartel.identity.entity.Role;
import com.kartel.identity.entity.User;
import com.kartel.identity.exception.EmailAlreadyExistException;
import com.kartel.identity.repository.RoleRepository;
import com.kartel.identity.repository.UserRepository;
import com.kartel.identity.util.UsernameGenerator;

@Service
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UsernameGenerator usernameGenerator;
    
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    
    
    
    public AuthServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            UsernameGenerator usernameGenerator,
            JwtService jwtService,
            AuthenticationManager authManager) {

    	
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.usernameGenerator = usernameGenerator;
		this.authManager = authManager;
		this.jwtService = jwtService;
    }

	@Override
	@Transactional
	public void register(RegisterRequestDTO request) {
		// TODO Auto-generated method stub
		String email = request.getEmail().trim().toLowerCase();
		
		if(userRepository.existsByEmail(email)) {
			throw new EmailAlreadyExistException("Email already registered");
			
		}
		
		String username = usernameGenerator.generateUsername(email);
		
		System.out.println(username);
		
		String hashedPassword = passwordEncoder.encode(request.getPassword());
		
		Role customerRole = roleRepository.findByName("CUSTOMER")
				.orElseThrow(()->
					new IllegalStateException("CUSTOMER role not found"));
		
		
				User user = new User();
				user.setUsername(username);
				user.setEmail(email);
				user.setHashedPassword(hashedPassword);
				user.addRole(customerRole);
				userRepository.save(user);
				
		
	}
	@Override
	public LoginResponse login(LoginRequest request) {
		
		String email = request.getEmail().trim().toLowerCase();
		
		Authentication authentication = authManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						email,
						request.getPassword()
						)
				
				);
		User user =userRepository.findByEmail(email)
				.orElseThrow(() ->
						new IllegalStateException("user not found")
						);
		
		Set<String> roles = user.getRoles()
				.stream()
				.map(role -> role.getName())
				.collect(Collectors.toSet());
		
		String accessToken = jwtService.generateAccessToken(
				user.getId(), roles);
		
		return new LoginResponse(
				accessToken,
				"Bearer",
				jwtService.getAccessTokenTtl(),
				roles
				);
	}

}
