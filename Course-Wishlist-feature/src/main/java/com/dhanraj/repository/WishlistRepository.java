package com.dhanraj.repository;
 
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dhanraj.model.WishlistItem;
 

@Repository
public interface WishlistRepository extends JpaRepository<WishlistItem, Long>{

	List<WishlistItem> findByUserId(Long userId);
	
	Optional<WishlistItem> findByUserIdAndCourseId(Long userId, Long courseId);
	
	void deleteByUserIdAndCourseId(Long userId, Long courseId);

}
