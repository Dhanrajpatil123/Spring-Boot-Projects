package com.dhanraj.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.StreamingHttpOutputMessage.Body;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.dhanraj.Entities.Book;
import com.dhanraj.Services.BookService;

//@Controller
@RestController
public class BookController {

	@Autowired
	private BookService bookService;

//	@GetMapping("/books")
////	@RequestMapping(value = "/books", method = RequestMethod.GET)
////	@ResponseBody
//	public List<Book> getBooks() {
//
//		Book book = new Book();
//
////		book.setId(101);
////		book.setTitle("Advance Java");
////		book.setAuthor("Dhanraj");
//
//		return this.bookService.getAllBooks();
//	}
	
	
	
	@GetMapping("/books")
	public ResponseEntity<List<Book>> getBooks() {

		List<Book> list = bookService.getAllBooks();
		
		if (list.size() <= 0) {
			
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		
//		return ResponseEntity.of(Optional.of(list));
		
		return ResponseEntity.status(HttpStatus.CREATED).body(list);
	}

	
	
	
	// get single book handler
//	@GetMapping("/books/{id}")
//	public Book getBook(@PathVariable("id") int id) {
//		
//		return bookService.getById(id);
//	}
	
	@GetMapping("/books/{id}")
	public ResponseEntity<Book> getBook(@PathVariable("id") int id) {
		
		Book book = bookService.getById(id);
		
		if (book == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		
		return ResponseEntity.of(Optional.of(book));
	}
	
	
	
//	@PostMapping("/books")
//	public Book addBook(@RequestBody Book book) {
//		
//		return this.bookService.addBook(book);
//	}
	
	
	@PostMapping("/books")
	public ResponseEntity<Book> addBook(@RequestBody Book book) {
		
		Book b = null;
		
		try {
			b = this.bookService.addBook(book);
			
			return ResponseEntity.status(HttpStatus.CREATED).build();
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		
	}
	
	
	
	
	
	// delete book
	
	@DeleteMapping("/books/{bookid}")
	public ResponseEntity<Void> deleteBoot(@PathVariable("bookid") int bookid) {
		
		 try {
			 this.bookService.deleteBook(bookid);
			 
//			 return ResponseEntity.status(404).build();
			 return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		 }
		 catch (Exception e) {
			// TODO: handle exception
			 e.printStackTrace();
			 
			 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		 }
	
	}
	
	
	// update the book
	
//	@PutMapping("/books/{bookid}")
//	public Book updateBook(@RequestBody Book book, @PathVariable("bookid") int bookid) {
//		
//		this.bookService.updateBook(book, bookid);
//		
//		return book;
//	}
	
	
	
	
	@PutMapping("/books/{bookid}")
	public ResponseEntity<Book> updateBook(@RequestBody Book book, @PathVariable("bookid") int bookid) {
		
		
		try {
			
			this.bookService.updateBook(book, bookid);
			
			return ResponseEntity.ok().body(book);
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		
	}

}























