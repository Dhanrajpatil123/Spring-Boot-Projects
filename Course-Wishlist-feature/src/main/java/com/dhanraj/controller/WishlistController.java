package com.dhanraj.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.exception.NotFoundException;
import com.dhanraj.model.WishlistItem;
import com.dhanraj.service.WishlistService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/wishlist")
@CrossOrigin(origins = "http://localhost:5174")
public class WishlistController {

	
	private final WishlistService wishlistService;
	
	
	@PostMapping("/add")
	public ResponseEntity<?> addWishlistItem(@RequestBody @Valid WishlistItem wishlistItem){
		
		try {
			
			WishlistItem item = this.wishlistService.addToWishList(wishlistItem);
			return ResponseEntity.status(HttpStatus.CREATED).body("Item Addes In Wishlist...\n : " + item); 
		}
		catch (IllegalArgumentException e) {
			
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.BAD_REQUEST);
		}
		catch (Exception e) {
			
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Map.of("error", "An unexpected error occurred", "details", e.getMessage()));
		}
	}
	
	
	
	
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<?> getWishList(@PathVariable Long userId){
		
		try {
			 
			return ResponseEntity.ok(this.wishlistService.getWishListByUserId(userId));
		} 
		catch (NotFoundException e) {
			
			return new ResponseEntity<>(Map.of("Message : ", e.getMessage()), HttpStatus.NOT_FOUND);
		}
		catch (Exception e) {
			 
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	
	
	
	@DeleteMapping("/remove/{userId}/{courseId}")
	public ResponseEntity<?> removeFromWishList(@PathVariable Long userId, @PathVariable  Long courseId){
		
		try {
			
			this.wishlistService.removeFromWishlistId(userId, courseId);
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Removed from wishlist");
			
		} 
		catch (NotFoundException e) {
			
			return new ResponseEntity<>(Map.of("message : ", e.getMessage()), HttpStatus.NOT_FOUND);
		}
		catch (Exception e) {
			
			return ResponseEntity.badRequest().body(e.getMessage());
		} 
	}
	
	
}







