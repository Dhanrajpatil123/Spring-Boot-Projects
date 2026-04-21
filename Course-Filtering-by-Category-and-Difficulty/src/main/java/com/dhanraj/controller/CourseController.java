package com.dhanraj.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.model.Course;
import com.dhanraj.service.CourseService;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CourseController {

	
	    @Autowired
	    private CourseService courseService;

	    
	    @GetMapping
	    public List<Course> getCourses(
	            @RequestParam(required = false) String category,
	            @RequestParam(required = false) String level) 
	    
	    {

	        if (category != null && level != null) {
	            
	        	return courseService.getCoursesByCategoryAndLevel(category, level);
	        } 
	        else if (category != null) {
	        
	        	return courseService.getCoursesByCategory(category);
	        } 
	        else if (level != null) {
	        
	        	return courseService.getCoursesByLevel(level);
	        } 
	        else {
	            return courseService.getAllCourses();
	        }
	    }
	    
	    @PostMapping
	    public Course addCourse(@RequestBody Course course) {
	        return courseService.saveCourse(course);
	    }

	    
}
