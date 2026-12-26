package com.kartel.identity.service;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
@Service
public class JwtService {
	private final JwtEncoder jwtEncoder;
	private final String issuer;
	private final long accessTokenTtl;
	public JwtService(
			
			JwtEncoder jwtEncoder, 
			@Value("${app.jwt.issuer}")
			String issuer, 
			@Value("${app.jwt.access-token-ttl}")
			long accessTokenTtl) {
		super();
		this.jwtEncoder = jwtEncoder;
		this.issuer = issuer;
		this.accessTokenTtl = accessTokenTtl;
	}
	
	public String generateAccessToken(UUID userId, Set<String> roles) {
		
		Instant now = Instant.now();
		
		JwtClaimsSet claims = JwtClaimsSet.builder()
				.issuer(issuer)
				.subject(userId.toString())
				.issuedAt(now)
				.expiresAt(now.plusSeconds(accessTokenTtl))
				.claim("roles", roles)
				.build();
		
		return jwtEncoder
				.encode(JwtEncoderParameters.from(claims))
				.getTokenValue();
		

	}
	
	public long getAccessTokenTtl() {
		return accessTokenTtl;
	}
	
	

}
