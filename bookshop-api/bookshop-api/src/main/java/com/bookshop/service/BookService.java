package com.bookshop.service;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.bookshop.dto.BookRequestDTO;
import com.bookshop.dto.BookResponseDTO;
import com.bookshop.entity.Book;
import com.bookshop.exception.BookDeletionException;
import com.bookshop.exception.BookNotFoundException;
import com.bookshop.repository.BookRepository;

/**
 * Service layer containing business logic.
 */
@Service
public class BookService {

    private static final Logger logger =
            LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponseDTO create(BookRequestDTO dto) {
        logger.info("Creating new book");

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());

        Book saved = bookRepository.save(book);
        return mapToDTO(saved);
    }

    public BookResponseDTO getById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found"));

        return mapToDTO(book);
    }

    public BookResponseDTO update(Long id, BookRequestDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found"));

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());

        Book updated = bookRepository.save(book);
        return mapToDTO(updated);
    }

    public void delete(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found"));

        LocalDateTime now = LocalDateTime.now();

        if (now.isBefore(book.getCreatedAt().plusWeeks(1))) {
            throw new BookDeletionException(
                    "Book can only be deleted after 1 week from creation");
        }

        if (now.isAfter(book.getCreatedAt().plusYears(1))) {
            throw new BookDeletionException(
                    "Book cannot be deleted after 1 year");
        }

        logger.info("Deleting book with id {}", id);
        bookRepository.delete(book);
    }

    private BookResponseDTO mapToDTO(Book book) {
        BookResponseDTO dto = new BookResponseDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPrice(book.getPrice());
        dto.setCreatedAt(book.getCreatedAt());
        return dto;
    }
}
