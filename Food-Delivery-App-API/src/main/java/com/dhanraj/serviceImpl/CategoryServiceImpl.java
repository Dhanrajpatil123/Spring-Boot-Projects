package com.dhanraj.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.model.Category;
import com.dhanraj.repository.CategoryRepository;
import com.dhanraj.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{
	
	
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	
	
	
	@Override
	public Category addCategory(Category category) {
		
		return categoryRepository.save(category);
	}
	
	

	@Override
	public List<Category> getAllCategory() {
		
		List<Category> allCategory = categoryRepository.findAll();
		return allCategory;
	}

	
	
	@Override
	public boolean deleteCategory(Long categoryId) {

		if (categoryRepository.existsById(categoryId)) {
			
			categoryRepository.deleteById(categoryId);
			return true;
		}
		
		return false;
	}
	
	
	
	
	
	
	
	
	

}
