package com.grow.book_store.controller;

import com.grow.book_store.dto.BookDto;
import com.grow.book_store.entity.Book;
import com.grow.book_store.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/book-store")
public class BookStoreController {
    private BookService bookService;

    @Autowired
    BookStoreController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome() {
        return ResponseEntity.ok("Welcome to Book Store");
    }

    @GetMapping("/{bookId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<BookDto> getBook(@PathVariable String bookId) {
        return ResponseEntity.ok(this.bookService.getBook(bookId));
    }

    @GetMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<BookDto>> getAllBook() {
        return ResponseEntity.ok(this.bookService.getAllBook());
    }

    @PostMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookDto> CreateBook(@RequestBody BookDto book) {
        return ResponseEntity.ok(this.bookService.CreateBook(book));
    }

    @PostMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<BookDto>> AddAll(@RequestBody List<BookDto> book) {
        return ResponseEntity.ok(this.bookService.addAll(book));
    }

    @PutMapping("/")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookDto> updateBook(@RequestBody BookDto book) {
        return ResponseEntity.ok(this.bookService.updateBook(book));
    }

    @DeleteMapping("/{bookId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Boolean> deleteBook(@PathVariable String bookId) {
        return ResponseEntity.ok(this.bookService.deleteBook(bookId));
    }
}
