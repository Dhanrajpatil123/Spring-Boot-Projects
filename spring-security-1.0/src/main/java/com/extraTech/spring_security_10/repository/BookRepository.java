package com.extraTech.spring_security_10.repository;

import com.extraTech.spring_security_10.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
}
