package com.dhanraj.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.dhanraj.Dao.BookRepository;
import com.dhanraj.Entities.Book;


@Component
public class BookService {
	
	@Autowired
	private BookRepository bookRepository;
	
//	private static List<Book> list = new ArrayList<>();
	
//	static {
//		list.add(new Book(102, "Spring Boot", "Dhanshri"));
//		list.add(new Book(103, "Java", "Raj"));
//		list.add(new Book(104, "Core Java", "Shri"));
//	}
	
	
	// get all books
	
	public List<Book> getAllBooks(){
		 List<Book> list = (List<Book>) this.bookRepository.findAll();
		return list;
	}
	
	
	// get single book by id
	public Book getById(int id) {
		
		Book book = null;
		try {
//			book = list.stream().filter(x -> (x.getId()) == id).findFirst().get();
			
			this.bookRepository.findById(id);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return book;
	}
	
	
	
	
	// adding a new book
	public Book addBook(Book b) {
		
		Book result = this.bookRepository.save(b);
		
//		list.add(b);
//		return b;
		return result;
	}
	
	
	// delete book
	
	public void deleteBook(int bid) {
		
//		list =  list.stream().filter(book -> book.getId() != bid).toList();
		
		this.bookRepository.deleteById(bid);
		
//		return list;
	}
	
	
	
	//update book
	
	public void updateBook(Book book, int bookid) {
		
//	 list = list.stream().map(b -> {
//		 
//				 if (b.getId() == bookid) {
//					 b.setTitle(book.getTitle());
//					 b.setAuthor(book.getAuthor());
//				 }
//				 return b;
//			 }).collect(Collectors.toList());
		
		book.setId(bookid);
		
		this.bookRepository.save(book);
		
	}
	
	
}























