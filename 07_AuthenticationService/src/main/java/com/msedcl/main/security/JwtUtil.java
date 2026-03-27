package com.msedcl.main.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JwtUtil {

	//This is your secret password for signing JWT token
	private final String SECRET="msedcl-msedcl-msedcl-msedcl-msedcl-msedcl";
	
	// Convert your secret string password into -> CRYPTOGRAPHIC KEY
		// Using some algorithm - HS265
	private Key getSignKey() {
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}
	
	// Generate token
	public String generateToken(String userName)  {
		
		return Jwts.builder().setSubject(userName)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() * 3600000))
				.signWith(getSignKey())
				.compact();
	}
	
	//Extract name from token
	
	public String extractUserName(String token) {
		return getClaims(token).getSubject();   
	}
	
	// Step 1 = Parse token
		// Step 2 = Verify signature
		// Step 3 = Return Claims
	public Claims getClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getSignKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
		
	}
}
