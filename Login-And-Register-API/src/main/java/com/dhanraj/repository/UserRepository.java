package com.dhanraj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.model.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	
	User findByEmail(String email);
	
	boolean existsByEmail(String email);
}

