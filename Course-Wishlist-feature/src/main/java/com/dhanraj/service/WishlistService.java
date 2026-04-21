package com.dhanraj.service;

import java.util.List;

import com.dhanraj.model.WishlistItem;

public interface WishlistService {

	
	WishlistItem addToWishList(WishlistItem wishlistItem);
	
	List<WishlistItem> getWishListByUserId(Long UserId);
	
	void removeFromWishlistId(Long userId, Long courseId);
	
	
	
}
