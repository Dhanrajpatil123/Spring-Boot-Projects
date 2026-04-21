package com.dhanraj.utils;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.dhanraj.model.User;
import com.dhanraj.repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JWTUtil {

	
	private final UserRepository userRepository;
	
	
	private Key getSignkey() {
		
		byte[] keyBytes = Base64.getDecoder().decode("29837423984723D283974293;D12322323423F474B5006B878yD232");
        return Keys.hmacShaKeyFor(keyBytes);
	}
	
	
	private Claims extractAllClaims(String token) {
		
		return Jwts.parserBuilder().setSigningKey(getSignkey()).build().parseClaimsJws(token)
					.getBody();
	}
	
	
	private <T> T extractClaim(String token, Function<Claims, T> claimsResolves) {
		
		final Claims claims = extractAllClaims(token);
		
		return claimsResolves.apply(claims);
	}
	
	
	public String extractUserName(String token) {
		return extractClaim(token, Claims::getSubject);
	}
	
	
	private Date extractExpiration(String token) {
		
		return extractClaim(token, Claims::getExpiration);
	}
	
	
	
	private boolean isTokenExpired(String token) {
		
		return extractExpiration(token).before(new Date());
	}
	
	
	
	public boolean isTokenValid(String token, UserDetails userDetails) {
		
		final String userName = extractUserName(token);
		
		return (userName.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}
	
	
	
	private String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
		
		return Jwts.builder().setClaims(extraClaims).setSubject(userDetails.getUsername())
					.setIssuedAt(new Date(System.currentTimeMillis()))
					.setExpiration(new Date(System.currentTimeMillis() * 1000 * 60 * 60 * 24))
					.signWith(getSignkey(), SignatureAlgorithm.HS256).compact();
	}
	
	
	
	public String generateToken(UserDetails userDetails, Long userId) {
		
		Map<String, Object> claims = new HashMap<>();
		claims.put("sub", userDetails.getUsername());
		claims.put("userId", userId);
		
		return generateToken(claims, userDetails);
		
		
	}
	
	
	
	public User getLoggedInUser() {
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		if (authentication != null && authentication.isAuthenticated()) {
			
			User user = (User) authentication.getPrincipal();
			
			Optional<User> optionalUser = userRepository.findById(user.getId());
			
			return optionalUser.orElse(null);
		}
		
		return null;
	}
	
	
}
