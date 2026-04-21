package com.dhanraj.serviceImplementation;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dhanraj.model.WishlistItem;
import com.dhanraj.repository.WishlistRepository;
import com.dhanraj.service.WishlistService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService{
	
	
	
	private final WishlistRepository wishlistRepository;
	

	@Override
	public WishlistItem addToWishList(WishlistItem wishlistItem) {
		
		
		
		return this.wishlistRepository.save(wishlistItem);
	}
	
	

	@Override
	public List<WishlistItem> getWishListByUserId(Long UserId) {
		 
		return this.wishlistRepository.findByUserId(UserId);
	}
	
	

	@Override
	@Transactional
	public void removeFromWishlistId(Long userId, Long courseId) {
		 
//		this.wishlistRepository.deleteByUserIdAndCourseId(userId, courseId);
		this.wishlistRepository.deleteByUserIdAndCourseId(userId, courseId);
	}

	
	
}
