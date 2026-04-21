package com.dhanraj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{

}
