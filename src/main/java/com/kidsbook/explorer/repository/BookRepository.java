package com.kidsbook.explorer.repository;

import com.kidsbook.explorer.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Spring Boot automatically provides: save(), findById(), findAll(), deleteById(), etc.

    // Custom method derived from method name! Spring will automatically write:
    // "SELECT * FROM books WHERE category = ?"
    List<Book> findByCategory(String category);

    // Custom method for searching titles (ignoring case)
    List<Book> findByTitleContainingIgnoreCase(String keyword);
}