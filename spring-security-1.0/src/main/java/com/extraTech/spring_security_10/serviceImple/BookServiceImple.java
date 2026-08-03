package com.extraTech.spring_security_10.serviceImple;

import com.extraTech.spring_security_10.dto.BookRequest;
import com.extraTech.spring_security_10.exception.BookNotFoundException;
import com.extraTech.spring_security_10.model.Book;
import com.extraTech.spring_security_10.repository.BookRepository;
import com.extraTech.spring_security_10.services.BooksService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class BookServiceImple implements BooksService {

    private final BookRepository bookRepository;

    @Override
    public Book addBook(BookRequest bookRequest) {

        Book newBook = Book.builder()
                .title(bookRequest.getTitle())
                .author(bookRequest.getAuthor())
                .price(bookRequest.getPrice())
                .category(bookRequest.getCategory())
                .quantity(bookRequest.getQuantity())
                .build();

        return this.bookRepository.save(newBook);
    }

    @Override
    public Book updateBook(Long bookId, BookRequest bookRequest) {

        Book existingBook = getBookById(bookId);

        existingBook.setTitle(bookRequest.getTitle());
        existingBook.setAuthor(bookRequest.getAuthor());
        existingBook.setPrice(bookRequest.getPrice());
        existingBook.setCategory(bookRequest.getCategory());
        existingBook.setQuantity(bookRequest.getQuantity());

        return this.bookRepository.save(existingBook);
    }

    @Override
    public void deleteBook(Long bookId) {

        Book book = getBookById(bookId);
        this.bookRepository.delete(book);

    }

    @Override
    public Book getBookById(Long bookId) {

        return this.bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book not found at Id : " + bookId));
    }


    @Override
    public List<Book> getAllBooks() {
        return this.bookRepository.findAll();
    }
}
