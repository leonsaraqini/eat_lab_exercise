package com.example.emt_lab_exercise.service.domain;

import com.example.emt_lab_exercise.model.domain.Book;
import com.example.emt_lab_exercise.model.domain.Category;

import java.util.List;
import java.util.Optional;

public interface BookService {

    Optional<Book> findById(Long id);

    List<Book> findAll();

    Book create(Book book);

    Optional<Book> update(Long id, Book book);

    Optional<Book> deleteById(Long id);

    Optional<Book> markAsRented(Long id);

    List<Book> findAllByCategory(Category category);
}
