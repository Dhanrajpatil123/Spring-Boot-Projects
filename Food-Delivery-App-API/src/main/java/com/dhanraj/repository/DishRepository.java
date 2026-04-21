package com.dhanraj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.model.Category;
import com.dhanraj.model.Dish;

public interface DishRepository extends JpaRepository<Dish, Long>{

	
	List<Dish> findByType(String type);  // veg or non-veg
	
	List<Dish> findByCategory(Category category);
	
	
}
