package com.dhanraj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dhanraj.model.Course;
import com.dhanraj.repository.CourseRepository;

@Service
public class CourseServiceImpl implements CourseService{

	
	
	@Autowired
    private CourseRepository courseRepository;

    @Override
    public Page<Course> getAllCourses(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

	
	
}
