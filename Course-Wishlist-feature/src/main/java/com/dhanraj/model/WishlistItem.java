package com.dhanraj.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "wishlist_Item")
@Getter
@Setter
public class WishlistItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "userId", nullable = false)
	@NotBlank
	private Long userId;
	
	@Column(name = "courseId", nullable = false)
	@NotBlank
	private Long courseId;
	
	@Column(name = "courseTitle", nullable = false)
	@NotBlank
	private String courseTitle;
	
	@Column(name = "courseDescription", nullable = false)
	@NotBlank
	private String courseDescription;
	
	@Column(name = "imageUrl", nullable = false)
	@NotBlank
	private String imageUrl;
	
	
	
}
