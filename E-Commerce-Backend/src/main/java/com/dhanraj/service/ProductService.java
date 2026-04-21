package com.dhanraj.service;

import java.util.List; 

import com.dhanraj.DTO.ProductRequestDTO;
import com.dhanraj.DTO.ProductResponseDTO;

public interface ProductService {

	ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO);
	
	List<ProductResponseDTO> getAllProducts();
	
	ProductResponseDTO getProductById(Long productId);
	
	ProductResponseDTO updateProduct(Long productId, ProductRequestDTO productRequestDTO);
	
	String deleteProductById(Long productId);
	
}
