package com.dhanraj.repository;

import org.springframework.data.repository.CrudRepository;

import com.dhanraj.entities.Student;

/**
 * create an Interface of entity class and extends CrudRepository
 *  CrudRepository<Student, Integer>
 *  JpaRepository<Student, Integer>
 *  ..here --> <class name of that entity class, PK data type>
 */
public interface StudentRepo extends CrudRepository<Student, Integer>{
	
	

}
