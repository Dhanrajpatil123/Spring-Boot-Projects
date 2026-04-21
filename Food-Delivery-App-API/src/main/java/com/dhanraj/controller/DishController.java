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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.dto.DishDTO;
import com.dhanraj.model.Dish;
import com.dhanraj.service.DishService;

@RestController
@RequestMapping("/api/dishes")
public class DishController {

	
	
	@Autowired
	private DishService dishService;
	
	
	@PostMapping("/add")
	public ResponseEntity<?> addDishes(@RequestBody Dish dish){
	
		Dish added = dishService.addDish(dish);
		
		return ResponseEntity.status(HttpStatus.CREATED).body("Successfully Added" + added);
	}
	
	
	
	@DeleteMapping("/{dishId}")
	public ResponseEntity<?> deleteDish(@PathVariable Long dishId){
		
		if(dishService.deleteDish(dishId)) {
			
			return ResponseEntity.ok("Deleted Successfully...");
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No Dish Found at id : " + dishId);
	}
	
	
	
	
	@GetMapping("/all")
	public ResponseEntity<List<DishDTO>> getAllDishes(){
		
		return ResponseEntity.ok(dishService.getAllDishes());
	}
	
	
	
	@GetMapping("/type")
	public ResponseEntity<?> getDishesByType(@RequestParam String type){
		
		return ResponseEntity.ok(dishService.getDishesByType(type));
	}
	
	
	
	@GetMapping("/category/{categoryId}")
	public ResponseEntity<List<DishDTO>> getDishesByCategory(@PathVariable Long categoryId){
		
		return ResponseEntity.ok(dishService.getDishesByCategory(categoryId));
	}
}
