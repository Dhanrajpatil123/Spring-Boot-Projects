package com.dhanraj.model;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.dhanraj.dto.UserDTO;
import com.dhanraj.enums.UserRoll;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class User implements UserDetails{

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String email;
	
	private String password;
	
	private String fistName;
	
	private String lastName;
	
	private UserRoll userRoll;
	
	public UserDTO getUserDto() {
		
		UserDTO userDTO = new UserDTO();
		
		userDTO.setId(this.id);
	    userDTO.setEmail(this.email);
	    userDTO.setFistName(this.fistName);  
	    userDTO.setLastName(this.lastName);
	    userDTO.setUserRoll(this.userRoll);

	    return userDTO;
	}
	
	

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		 
		return List.of(new SimpleGrantedAuthority(userRoll.name()));
	}
	
	

	@Override
	public String getUsername() {
		 
		return email;
	}
	
	
	@Override
    public boolean isAccountNonExpired() {
        return true;
    }

    
	
	@Override
    public boolean isAccountNonLocked() {
        return true;
    }
    
    

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
    
    
    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
	
}
