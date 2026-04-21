package com.dhanraj;

import java.io.IOException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SpringConfiguration {

	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		
		
		return http
				.authorizeHttpRequests(registry -> {
					registry.requestMatchers("/", "/login").permitAll();
					registry.requestMatchers("/user").authenticated();
					registry.requestMatchers("/profile").permitAll();
					registry.anyRequest().authenticated();
				})
				
//				.oauth2Login(Customizer.withDefaults())
				.oauth2Login(oauth2login -> {
					
					oauth2login
					
					.loginPage("/login")
					
					.successHandler(new AuthenticationSuccessHandler() {
						
						@Override
						public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
								Authentication authentication) throws IOException, ServletException {
							// TODO Auto-generated method stub
							
							response.sendRedirect("/profile");
						}
					});
				})
//				.formLogin(Customizer.withDefaults())   // default login page provided by the spring boot
				.build();
		
	}
	
	
}
