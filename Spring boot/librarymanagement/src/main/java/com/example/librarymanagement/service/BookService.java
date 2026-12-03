
package com.example.librarymanagement.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    private void validateBook(Book book) {

        if (book.getTotalCopies() < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Total copies cannot be negative");
        }

        if (book.getAvailableCopies() < 0 ||
            book.getAvailableCopies() > book.getTotalCopies()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Available copies must be between 0 and total copies");
        }

        if (book.getBookTitle() == null || book.getBookTitle().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Book title is required");
        }

        if (book.getAuthorName() == null || book.getAuthorName().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Author name is required");
        }
    }

    public Book addBook(Book book) {
        validateBook(book);
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(int id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Book not found"));
    }

    public Book updateBook(int id, Book updatedBook) {

        Book book = getBookById(id);

        validateBook(updatedBook);

        book.setBookTitle(updatedBook.getBookTitle());
        book.setAuthorName(updatedBook.getAuthorName());
        book.setCategory(updatedBook.getCategory());
        book.setPublisher(updatedBook.getPublisher());
        book.setPrice(updatedBook.getPrice());
        book.setTotalCopies(updatedBook.getTotalCopies());
        book.setAvailableCopies(updatedBook.getAvailableCopies());

        return bookRepository.save(book);
    }

    public String deleteBook(int id) {

        Book book = getBookById(id);

        bookRepository.delete(book);

        return "Book deleted successfully";
    }

    public List<Book> getBooksByAuthor(String authorName) {
        return bookRepository.findByAuthorNameContainingIgnoreCase(authorName);
    }

    public List<Book> getBooksByCategory(String category) {
        return bookRepository.findByCategoryIgnoreCase(category);
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableCopiesGreaterThan(0);
    }

    public List<Book> getUnavailableBooks() {
        return bookRepository.findByAvailableCopies(0);
    }
}
