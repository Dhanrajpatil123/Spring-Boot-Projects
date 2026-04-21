package com.dhanraj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.dhanraj.entity.Student; 


public interface StudentRepo extends JpaRepository<Student, Integer>{

	
	Student findByName(String name);
	
	Student findByAddress(String address);
	
	Student findByNameAndAddress(String name, String address);
	
	
	// Custom Query
	
	@Query("select s from Student s where s.name = ?1 and s.address = ?2")
	Student getStudentNameAndAddress(String name, String address);  // the method name need not be this way, we can give any name
	
	
	@Query("select s from Student s where s.name like :ad")
	List<Student> searchName(@Param(value = "ad") String nm);
	
	
	
	List<Student> findByNameOrAddress(String name, String address);
	
	
//	@Query("select u from Student u where u.name =: nm or u.address =: ad")
//	List<Student> getByNameOrAddress(@Param(value = "nm") String nm, @Param(value = "ad") String ad);
	
	
	List<Student> findByAddressIsNull();
	
	List<Student> findByAddressIsNotNull();
	
	List<Student> findByNameLike(String name);
	
	List<Student> findByNameStartingWith(String name);
	
	List<Student> findByNameContaining(String name);
	
	List<Student> findByOrderByNameDesc();
	
	boolean existsByName(String name);
}
