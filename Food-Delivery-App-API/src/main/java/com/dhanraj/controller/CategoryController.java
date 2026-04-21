package com.dhanraj.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.model.Category;
import com.dhanraj.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;

	@PostMapping
	public ResponseEntity<?> addCategory(@RequestBody Category category) {

		Category categoryAdded = categoryService.addCategory(category);

		return ResponseEntity.status(HttpStatus.CREATED).body("Category Added Successfully...");
	}

	
	
	@GetMapping
	public ResponseEntity<?> getAllCategory() {

		List<Category> categories = categoryService.getAllCategory();

		return ResponseEntity.ok(categories);
	}

	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
		
		if (categoryService.deleteCategory(id)) {
		
			return ResponseEntity.ok("Successfully Deleted...");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Category Not Found...");
	}
	

}
