package com.bookshop.service;

import com.bookshop.entity.Book;
import com.bookshop.exception.BookDeletionException;
import com.bookshop.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for BookService delete rules.
 */
@SpringBootTest
class BookServiceTest {

    @Autowired
    private BookService bookService;

    @Autowired
    private BookRepository bookRepository;

    private Book book;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();

        book = new Book();
        book.setTitle("Test Book");
        book.setAuthor("Test Author");
        book.setPrice(BigDecimal.valueOf(100));
    }

    @Test
    void shouldFailWhenDeletingBookBeforeOneWeek() {
        book.setCreatedAt(LocalDateTime.now().minusDays(3));
        book = bookRepository.save(book);

        BookDeletionException ex = assertThrows(
                BookDeletionException.class,
                () -> bookService.delete(book.getId())
        );

        assertEquals(
                "Book can only be deleted after 1 week from creation",
                ex.getMessage()
        );
    }

    @Test
    void shouldDeleteBookBetweenOneWeekAndOneYear() {
        book.setCreatedAt(LocalDateTime.now().minusDays(10));
        book = bookRepository.save(book);

        bookService.delete(book.getId());

        assertFalse(bookRepository.findById(book.getId()).isPresent());
    }

    @Test
    void shouldFailWhenDeletingBookAfterOneYear() {
        book.setCreatedAt(LocalDateTime.now().minusYears(2));
        book = bookRepository.save(book);

        BookDeletionException ex = assertThrows(
                BookDeletionException.class,
                () -> bookService.delete(book.getId())
        );

        assertEquals(
                "Book cannot be deleted after 1 year",
                ex.getMessage()
        );
    }
}
