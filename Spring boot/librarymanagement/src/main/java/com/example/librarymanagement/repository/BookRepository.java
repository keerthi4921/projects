
package com.example.librarymanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.librarymanagement.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    List<Book> findByAuthorNameContainingIgnoreCase(String authorName);

    List<Book> findByCategoryIgnoreCase(String category);

    List<Book> findByAvailableCopiesGreaterThan(int copies);

    List<Book> findByAvailableCopies(int copies);
}
