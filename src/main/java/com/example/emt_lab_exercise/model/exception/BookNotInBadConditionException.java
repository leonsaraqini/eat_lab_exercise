package com.example.emt_lab_exercise.model.exception;

public class BookNotInBadConditionException extends RuntimeException {

    public BookNotInBadConditionException(Long id) {
        super("Book with id " + id + " cannot be deleted because it is not in BAD condition.");
    }
}
