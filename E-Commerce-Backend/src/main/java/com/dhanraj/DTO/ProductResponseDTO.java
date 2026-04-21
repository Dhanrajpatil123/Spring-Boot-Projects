package com.dhanraj.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDTO {

	private long id;
	
	private String name;
	
	private String description;
	
	private double price;
	
}
