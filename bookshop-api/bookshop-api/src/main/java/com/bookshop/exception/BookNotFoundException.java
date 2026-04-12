package com.bookshop.exception;

/**
 * Thrown when a book is not found.
 */
public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(String message) {
        super(message);
    }
}
