package com.dhanraj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhanraj.model.Course;


@Repository
public interface CourseRepository extends JpaRepository<Course, Long>{
	
	List<Course> findByCategoryAndLevel(String category, String level);

    List<Course> findByCategory(String category);

    List<Course> findByLevel(String level);

}
