package com.dhanraj.service;

import java.util.List;

import com.dhanraj.dto.DishDTO;
import com.dhanraj.model.Dish;

public interface DishService {

	Dish addDish(Dish dish);
	
	boolean deleteDish(Long dishId);
	
	List<DishDTO> getAllDishes();
	
	List<DishDTO> getDishesByType(String Type);
	
	List<DishDTO> getDishesByCategory(Long categotyId);
	
}
