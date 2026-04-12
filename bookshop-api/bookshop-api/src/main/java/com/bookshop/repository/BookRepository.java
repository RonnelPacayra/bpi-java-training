package com.bookshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookshop.entity.Book;

/**
 * Repository for Book persistence operations.
 */
public interface BookRepository extends JpaRepository<Book, Long> {
}
