package com.dhanraj.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.DTO.ProductRequestDTO;
import com.dhanraj.DTO.ProductResponseDTO;
import com.dhanraj.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController { 

	private final ProductService productService;
	
	
	@PostMapping("/saveProduct")
	public ResponseEntity<?> addProduct(@RequestBody @Valid ProductRequestDTO productRequestDTO){
		
		try {
			return ResponseEntity.ok(this.productService.addProduct(productRequestDTO));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(Map.of("error : ", e.getMessage()));
		} 
	}
	
	
	@GetMapping("/allProducts")
	public ResponseEntity<?> getAllProducts( ProductResponseDTO dto){
		
		try { 
			return ResponseEntity.ok(this.productService.getAllProducts());
		}
		catch (Exception e) {
			return ResponseEntity.notFound().build();
		}
	}
	
	
	@GetMapping("/{productId}")
	public ResponseEntity<?> getProductById(@PathVariable(name = "productId") Long prodId){
		
		try {
			return ResponseEntity.ok(this.productService.getProductById(prodId));
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(Map.of("error : ", e.getMessage()));
		}
	}
	
	
	@DeleteMapping("/{productId}")
	public ResponseEntity<?> deleteProductById(@PathVariable(name = "productId") Long prodId){
		
		try {
			this.productService.deleteProductById(prodId);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Deleted...");
		} 
		catch (Exception e) {
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.NOT_FOUND); 
		}
	}
	
	
	@PutMapping("/{productId}")
	public ResponseEntity<?> updateProduct(@PathVariable(name = "productId") Long prodId, @RequestBody ProductRequestDTO dto){
		
		try {
			
			return ResponseEntity.ok(this.productService.updateProduct(prodId, dto));
		} catch (Exception e) {
			return new ResponseEntity<>(Map.of("Error : ", e.getMessage()), HttpStatus.BAD_REQUEST);
		}
	}
	
	
}
