package com.dhanraj.serviceImplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.model.Course;
import com.dhanraj.repository.CourseRepository;
import com.dhanraj.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService{

	@Autowired
    private CourseRepository courseRepository;

	
    @Override
    public List<Course> getAllCourses() {
    	
        return courseRepository.findAll();
    }

    
    
    @Override
    public List<Course> getCoursesByCategoryAndLevel(String category, String level) {
    	
        return courseRepository.findByCategoryAndLevel(category, level);
    }
    
    

    @Override
    public List<Course> getCoursesByCategory(String category) {
    	
        return courseRepository.findByCategory(category);
    }

    
    
    @Override
    public List<Course> getCoursesByLevel(String level) {
    	
        return courseRepository.findByLevel(level);
    }
	
    
    @Override
    public Course saveCourse(Course course) {
    	
        return courseRepository.save(course);
    }

}
