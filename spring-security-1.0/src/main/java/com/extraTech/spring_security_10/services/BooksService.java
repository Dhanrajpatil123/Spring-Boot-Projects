package com.extraTech.spring_security_10.services;

import com.extraTech.spring_security_10.dto.BookRequest;
import com.extraTech.spring_security_10.model.Book;

import java.util.List;

public interface BooksService {

    Book addBook(BookRequest bookRequest);

    Book updateBook(Long bookId, BookRequest bookRequest);

    void deleteBook(Long bookId);

    Book getBookById(Long bookId);

    List<Book> getAllBooks();

}
