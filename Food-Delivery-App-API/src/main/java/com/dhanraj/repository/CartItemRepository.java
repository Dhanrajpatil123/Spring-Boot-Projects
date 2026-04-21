package com.dhanraj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.model.CartItem;
import com.dhanraj.model.Category;
import com.dhanraj.model.User;

public interface CartItemRepository extends JpaRepository<Category, Long>{

	List<CartItem> findByUser(User user);
	
	void deleteByUser(User user);
	
}
