package com.dhanraj.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DishDTO {

	private Long id;
	
	private String name;
	
	private String description;
	
	private double price; 
	
	private String type; // "VEG" or "NON_VEG"
	
    private String categoryName; // Instead of full Category object, we send only category name
}
