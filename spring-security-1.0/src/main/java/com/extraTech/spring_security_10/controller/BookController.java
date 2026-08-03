package com.extraTech.spring_security_10.controller;


import com.extraTech.spring_security_10.dto.BookRequest;
import com.extraTech.spring_security_10.model.Book;
import com.extraTech.spring_security_10.services.BooksService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/book")
public class BookController {

     private final BooksService booksService;

     @PostMapping
     public ResponseEntity<?> addBook(@Valid @RequestBody BookRequest bookRequest) {

         Book saveBook = this.booksService.addBook(bookRequest);

         return ResponseEntity
                 .status(HttpStatus.CREATED)
                 .body(saveBook);
     }

     @GetMapping("/{bookId}")
     public ResponseEntity<?> getBookById(@PathVariable Long bookId) {
         Book book = this.booksService.getBookById(bookId);

         return ResponseEntity
                 .status(HttpStatus.OK)
                 .body(book);
     }

     @GetMapping("/allbooks")
    public ResponseEntity<?> getAllBooks() {
         List<Book> books = this.booksService.getAllBooks();

         return ResponseEntity
                 .status(HttpStatus.OK)
                 .body(books);
     }


     @DeleteMapping("/{bookId}")
     public ResponseEntity<?> deleteBookById(@PathVariable Long bookId) {
         this.booksService.deleteBook(bookId);

         return ResponseEntity
                 .status(HttpStatus.NO_CONTENT)
                 .body("Book Deleted");
     }


     @PutMapping("/{bookId}")
    public ResponseEntity<?> updateBook(@PathVariable Long bookId,
                                        @Valid @RequestBody BookRequest bookRequest) {

         Book updateBook = this.booksService.updateBook(bookId, bookRequest);

         return ResponseEntity
                 .status(HttpStatus.OK)
                 .body(updateBook);
     }

}
