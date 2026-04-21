package com.dhanraj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}
