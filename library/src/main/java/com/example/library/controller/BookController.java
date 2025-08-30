package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.service.BookService;
import com.example.library.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final ReservationService reservationService;

    @GetMapping("/books/public")
    public String publicCatalog(Model model) {
        model.addAttribute("books", bookService.getAvailableBooks());
        return "books/public-catalog";
    }

    @GetMapping("/books")
    public String listBooks(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("username", auth.getName());
        return "books/list";
    }

    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable Long id, Model model) {
        Optional<Book> book = bookService.getBookById(id);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            return "books/detail";
        }
        return "redirect:/books";
    }

    @PostMapping("/books/{id}/reserve")
    public String reserveBook(@PathVariable Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        if (bookService.reserveBook(id, username)) {
            reservationService.createReservation(id, username);
        }
        return "redirect:/books";
    }

    @GetMapping("/books/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/add";
    }

    @PostMapping("/books")
    public String addBook(@ModelAttribute Book book) {
        book.setAvailable(true);
        bookService.addBook(book);
        return "redirect:/books";
    }

    @GetMapping("/books/edit/{id}")
    public String editBookForm(@PathVariable Long id, Model model) {
        Optional<Book> book = bookService.getBookById(id);
        if (book.isPresent()) {
            model.addAttribute("book", book.get());
            return "books/add";
        }
        return "redirect:/books";
    }

    @PutMapping("/books/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book) {
        book.setId(id);
        bookService.updateBook(book);
        return "redirect:/books";
    }

    @GetMapping("/reservations")
    public String listReservations(Model model) {
        model.addAttribute("reservations", reservationService.getAllReservations());
        return "reservations/list";
    }

    @PostMapping("/reservations/{id}/approve")
    public String approveReservation(@PathVariable Long id, @RequestParam boolean approved) {
        reservationService.approveReservation(id, approved);
        return "redirect:/reservations";
    }
}
