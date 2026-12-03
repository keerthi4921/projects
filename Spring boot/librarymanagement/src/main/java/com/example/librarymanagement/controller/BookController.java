
package com.example.librarymanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable int id,
                           @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        return bookService.deleteBook(id);
    }

    @GetMapping("/author/{authorName}")
    public List<Book> getBooksByAuthor(
            @PathVariable String authorName) {
        return bookService.getBooksByAuthor(authorName);
    }

    @GetMapping("/category/{category}")
    public List<Book> getBooksByCategory(
            @PathVariable String category) {
        return bookService.getBooksByCategory(category);
    }

    @GetMapping("/available")
    public List<Book> getAvailableBooks() {
        return bookService.getAvailableBooks();
    }

    @GetMapping("/unavailable")
    public List<Book> getUnavailableBooks() {
        return bookService.getUnavailableBooks();
    }
}
