package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findAvailableBooks();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    @PostAuthorize("hasRole('ADMIN')")
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public boolean reserveBook(Long id, String username) {
        Optional<Book> bookOpt = bookRepository.findById(id);
        if (bookOpt.isPresent() && bookOpt.get().isAvailable()) {
            Book book = bookOpt.get();
            book.setAvailable(false);
            bookRepository.save(book);
            return true;
        }
        return false;
    }
}
