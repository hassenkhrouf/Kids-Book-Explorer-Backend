package com.kidsbook.explorer.service;

import com.kidsbook.explorer.entity.Book;
import com.kidsbook.explorer.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    public List<Book> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category);
    }

    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    // NEW: Delete a book by its ID
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}