package com.dhanraj.service;

import java.util.List;

import com.dhanraj.model.Course;

public interface CourseService {

	 List<Course> getAllCourses();
	 
	 List<Course> getCoursesByCategoryAndLevel(String category, String level);
	 
	 List<Course> getCoursesByCategory(String category);
	 
	 List<Course> getCoursesByLevel(String level);
	    
	 Course saveCourse(Course course);

}
