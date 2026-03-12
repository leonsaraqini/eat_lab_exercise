package com.example.emt_lab_exercise.model.exception;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(Long id) {
        super("Book with id " + id + " was not found.");
    }
}
