package com.dhanraj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer>{

}
