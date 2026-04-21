package com.dhanraj.configs;

import java.io.IOException;

import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.dhanraj.service.jwt.UserService;
import com.dhanraj.utils.JWTUtil;

import io.micrometer.common.util.StringUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JWTAuthenticationFilter  extends OncePerRequestFilter{
	
	
	
	
	private final JWTUtil jwtUtil;
	
	private final UserService userService;
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull FilterChain filterChain)
			throws ServletException, IOException {
		
		final String autherHeader = request.getHeader("Authorization");
		
		final String jwt;
		
		final String userEmail;
		
		
		if (StringUtils.isEmpty(autherHeader) || !autherHeader.startsWith("Bearer ")) {
			
			filterChain.doFilter(request, response);
			
			return;
		}
		
		
		jwt = autherHeader.substring(7);
		
		userEmail = jwtUtil.extractUserName(jwt);
		
		if(StringUtils.isNotEmpty(userEmail) && SecurityContextHolder.getContext().getAuthentication() == null) {
			
			UserDetails userDetails = userService.userDetailsService().loadUserByUsername(userEmail);
			
			if(jwtUtil.isTokenValid(userEmail, userDetails)) {
				
				SecurityContext context = SecurityContextHolder.createEmptyContext();
				
				UsernamePasswordAuthenticationToken authenticationToken = 
						new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
				
				authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				
				context.setAuthentication(authenticationToken);
				SecurityContextHolder.setContext(context);
			}
		}
		
		
		filterChain.doFilter(request, response);
	}

	
	
}
