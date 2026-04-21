package com.dhanraj.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.dto.DishDTO;
import com.dhanraj.model.Category;
import com.dhanraj.model.Dish;
import com.dhanraj.repository.CategoryRepository;
import com.dhanraj.repository.DishRepository;
import com.dhanraj.service.DishService;

@Service
public class DishServiceImpl implements DishService{
	
	
	@Autowired
	private DishRepository dishRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;

	
	
	@Override
	public Dish addDish(Dish dish) {
		
		Long categoryId = dish.getCategory().getId();
		
		Category category = categoryRepository.findById(categoryId)
									.orElseThrow(() -> new RuntimeException("Category not found with id: \n" + categoryId));
		
		dish.setCategory(category);
		
		return dishRepository.save(dish);
	}
	
	

	@Override
	public boolean deleteDish(Long dishId) {
		
		if(dishRepository.existsById(dishId)) {
			
			dishRepository.deleteById(dishId);
			return true;
		}
		
		return false;
	}
	
	

	@Override
	public List<DishDTO> getAllDishes() { 
		
		return dishRepository.findAll()
					.stream()
					.map(this::mapToDTO)
					.toList();
	}
	

	@Override
	public List<DishDTO> getDishesByType(String Type) {
		 
		return dishRepository.findByType(Type)
				.stream()
				.map(this::mapToDTO)
				.toList();
	}
	
	

	@Override
	public List<DishDTO> getDishesByCategory(Long categotyId) {
		 
		Optional<Category> categoryOptional = categoryRepository.findById(categotyId);
		
		if(categoryOptional.isPresent()) {
			
			return dishRepository.findByCategory(categoryOptional.get())
					.stream()
					.map(this::mapToDTO)
					.toList();
		}
		
		return List.of();
	}


	
	
	
	private DishDTO mapToDTO(Dish dish) {
		
		return DishDTO.builder()
				.id(dish.getId())
                .name(dish.getName())
                .description(dish.getDescription())
                .price(dish.getPrice())
                .type(dish.getType())
                .categoryName(dish.getCategory().getName())
				.build();
	}
	
	
	
}
