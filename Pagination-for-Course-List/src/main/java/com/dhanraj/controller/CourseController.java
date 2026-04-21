package com.dhanraj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.model.Course;
import com.dhanraj.service.CourseService;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/courses")
public class CourseController {
	
	
	 @Autowired
	    private CourseService courseService;

	    @GetMapping
	    public Page<Course> getCourses(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "6") int size
	    ) {
	        return courseService.getAllCourses(PageRequest.of(page, size));
	    }

}
