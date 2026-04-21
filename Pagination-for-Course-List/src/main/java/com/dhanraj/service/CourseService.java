package com.dhanraj.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.dhanraj.model.Course;

public interface CourseService {
	
	Page<Course> getAllCourses(Pageable pageable);

}
