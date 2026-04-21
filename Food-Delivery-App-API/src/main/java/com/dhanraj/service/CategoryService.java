package com.dhanraj.service;

import java.util.List;

import com.dhanraj.model.Category;

public interface CategoryService {

	Category addCategory(Category category);
	
	List<Category> getAllCategory();
	
	boolean deleteCategory(Long categoryId);
	
}
