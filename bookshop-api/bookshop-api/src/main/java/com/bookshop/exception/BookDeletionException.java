package com.bookshop.exception;

/**
 * Thrown when a book cannot be deleted due to business rules.
 */
public class BookDeletionException extends RuntimeException {

    public BookDeletionException(String message) {
        super(message);
    }
}
