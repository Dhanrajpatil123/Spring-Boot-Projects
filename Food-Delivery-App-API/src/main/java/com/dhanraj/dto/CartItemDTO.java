package com.dhanraj.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemDTO {

	
	private Long id;
	
	private Long dishId;
	
	private String dishName;
	
	private double dishPrice;
	
	private int quantity;
	
	private double totalPrice;
}
