package com.example.library.repository;


import com.example.library.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;



@Repository
public class BookRepository {
    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookRepository() {
        save(new Book(null, "The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5", true));
        save(new Book(null, "To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4", true));
        save(new Book(null, "1984", "George Orwell", "978-0-452-28423-4", true));
        save(new Book(null, "Pride and Prejudice", "Jane Austen", "978-0-14-143951-8", false));
        save(new Book(null, "The Catcher in the Rye", "J.D. Salinger", "978-0-316-76948-0", true));
    }

    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book save(Book book) {
        if (book.getId() == null) {
            book.setId(idGenerator.getAndIncrement());
        }
        books.put(book.getId(), book);
        return book;
    }

    public void deleteById(Long id) {
        books.remove(id);
    }

    public List<Book> findAvailableBooks() {
        return books.values().stream()
                .filter(Book::isAvailable)
                .toList();
    }
}

