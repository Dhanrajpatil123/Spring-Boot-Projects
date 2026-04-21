package com.dhanraj.Dao;

import org.springframework.data.repository.CrudRepository;

import com.dhanraj.Entities.Book;

public interface BookRepository extends CrudRepository<Book, Integer>{

	public Book findById(int id);
}
