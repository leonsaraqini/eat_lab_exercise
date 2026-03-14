package com.example.emt_lab_exercise.web.handler;

import com.example.emt_lab_exercise.model.exception.AuthorNotFoundException;
import com.example.emt_lab_exercise.model.exception.BookNoAvailableCopiesException;
import com.example.emt_lab_exercise.model.exception.BookNotFoundException;
import com.example.emt_lab_exercise.model.exception.BookNotInBadConditionException;
import com.example.emt_lab_exercise.web.controller.BookController;
import com.example.emt_lab_exercise.web.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = BookController.class)
public class BookControllerExceptionHandler {

    @ExceptionHandler(AuthorNotFoundException.class)
    public ResponseEntity<ApiError> handleAuthorNotFound(AuthorNotFoundException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiError.of(HttpStatus.NOT_FOUND, exception.getMessage()));
    }

    @ExceptionHandler(BookNotInBadConditionException.class)
    public ResponseEntity<ApiError> handleBookNotInBadCondition(BookNotInBadConditionException exception) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiError.of(HttpStatus.BAD_REQUEST, exception.getMessage()));
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ApiError> handleBookNotFound(BookNotFoundException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiError.of(HttpStatus.NOT_FOUND, exception.getMessage()));
    }


    @ExceptionHandler(BookNoAvailableCopiesException.class)
    public ResponseEntity<ApiError> handleBookNoAvailableCopiesException(BookNoAvailableCopiesException exception) {
        return ResponseEntity
                .status(HttpStatus. BAD_REQUEST)
                .body(ApiError.of(HttpStatus.BAD_REQUEST, exception.getMessage()));
    }
}
