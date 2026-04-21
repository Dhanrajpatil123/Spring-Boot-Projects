package com.dhanraj.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	@Bean
	public UserDetailsService getUserDetailsService() {
		
		return new CustomeUserDetailsService();
	}
	
	
	
	@Bean
	public DaoAuthenticationProvider getAuthenticationProvider() {
		
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
		authenticationProvider.setUserDetailsService(getUserDetailsService());
		
		authenticationProvider.setPasswordEncoder(passwordEncoder());
		
		return authenticationProvider;
	}
	
	
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

	    http
	        .csrf(csrf -> csrf.disable()) // Disabling CSRF (caution: disable only if needed)
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/", "/register", "/login", "/saveUser")
	                .permitAll() // Public access to specific endpoints
	            .requestMatchers("/user/**")
	                .authenticated() // Restricting /user/** endpoints to authenticated users
	        )
	        .formLogin(form -> form
	            .loginPage("/signin") // Custom login page
	            .loginProcessingUrl("/user/profile") // Endpoint for form submission
	            // .usernameParameter("email") // Uncomment if using email as username
	            .defaultSuccessUrl("/user/profile", true) // Redirect after successful login
	            .permitAll() // Allowing access to the login page and form submission
	        );

	    return http.build();
	}
	
	
}
