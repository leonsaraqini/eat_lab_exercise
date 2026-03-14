package com.example.emt_lab_exercise.model.exception;

public class BookNoAvailableCopiesException extends RuntimeException {

    public BookNoAvailableCopiesException(Long id) {
        super("Book with id " + id + " has no available copies.");
    }
}
