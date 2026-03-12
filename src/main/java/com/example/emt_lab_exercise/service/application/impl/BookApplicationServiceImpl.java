package com.example.emt_lab_exercise.service.application.impl;

import java.util.List;
import java.util.Optional;

import com.example.emt_lab_exercise.model.domain.*;
import com.example.emt_lab_exercise.model.dto.CreateBookDto;
import com.example.emt_lab_exercise.model.dto.DisplayBookDto;
import com.example.emt_lab_exercise.model.dto.UpdateBookDto;
import com.example.emt_lab_exercise.model.exception.AuthorNotFoundException;
import com.example.emt_lab_exercise.service.application.BookApplicationService;
import com.example.emt_lab_exercise.service.domain.AuthorService;
import com.example.emt_lab_exercise.service.domain.BookService;
import org.springframework.stereotype.Service;

@Service
public class BookApplicationServiceImpl implements BookApplicationService {

    private final AuthorService authorService;
    private final BookService bookService;

    public BookApplicationServiceImpl(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    @Override
    public Optional<DisplayBookDto> findById(Long id) {
        return bookService.findById(id)
                .map(DisplayBookDto::from);
    }

    @Override
    public List<DisplayBookDto> findAll() {
        return DisplayBookDto.from(bookService.findAll());
    }

    @Override
    public DisplayBookDto create(CreateBookDto createBookDto) {
        Author author = authorService.findById(createBookDto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException(createBookDto.authorId()));

        return DisplayBookDto.from(
                bookService.create(createBookDto.toBook(author))
        );
    }

    @Override
    public Optional<DisplayBookDto> update(Long id, UpdateBookDto updateBookDto) {
        Author author = authorService.findById(updateBookDto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException(updateBookDto.authorId()));

        return bookService.update(
                        id,
                        updateBookDto.toBook(author)
                )
                .map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDto> deleteById(Long id) {
        return bookService.deleteById(id)
                .map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDto> markAsRented(Long id) {
        return bookService.markAsRented(id)
                .map(DisplayBookDto::from);
    }

    @Override
    public List<DisplayBookDto> findAllByCategory(Category category) {
        return DisplayBookDto.from(bookService.findAllByCategory(category));
    }
}
