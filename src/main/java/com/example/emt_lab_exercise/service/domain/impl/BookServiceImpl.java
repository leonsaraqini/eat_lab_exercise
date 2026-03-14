package com.example.emt_lab_exercise.service.domain.impl;

import java.util.List;
import java.util.Optional;

import com.example.emt_lab_exercise.model.domain.Book;
import com.example.emt_lab_exercise.model.domain.Category;
import com.example.emt_lab_exercise.model.domain.Condition;
import com.example.emt_lab_exercise.model.exception.BookNoAvailableCopiesException;
import com.example.emt_lab_exercise.model.exception.BookNotInBadConditionException;
import com.example.emt_lab_exercise.repository.BookRepository;
import com.example.emt_lab_exercise.service.domain.BookService;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findByIdAndDeletedFalse(id);
    }

    @Override
    public List<Book> findAll() {
        return bookRepository.findAllByDeletedFalse();
    }

    @Override
    public Book create(Book book) {
        book.setDeleted(false);
        return bookRepository.save(book);
    }

    @Override
    public Optional<Book> update(Long id, Book updatedBook) {
        return bookRepository.findByIdAndDeletedFalse(id)
                .map(existingBook -> {
                    existingBook.setName(updatedBook.getName());
                    existingBook.setCategory(updatedBook.getCategory());
                    existingBook.setAuthor(updatedBook.getAuthor());
                    existingBook.setState(updatedBook.getState());
                    existingBook.setAvailableCopies(updatedBook.getAvailableCopies());
                    return bookRepository.save(existingBook);
                });
    }

    @Override
    public Optional<Book> deleteById(Long id) {
        return bookRepository.findByIdAndDeletedFalse(id)
                .map(book -> {
                    if (book.getState() != Condition.BAD) {
                        throw new BookNotInBadConditionException(id);
                    }

                    book.setDeleted(true);
                    return bookRepository.save(book);
                });
    }

    @Override
    public Optional<Book> markAsRented(Long id) {
        return bookRepository.findByIdAndDeletedFalse(id)
                .map(book -> {
                    if(book.getAvailableCopies() == 0) throw new BookNoAvailableCopiesException(id);

                    book.setAvailableCopies(book.getAvailableCopies() - 1);
                    return bookRepository.save(book);
                });
    }

    @Override
    public List<Book> findAllByCategory(Category category) {
        return bookRepository.findAllByCategoryAndDeletedFalse(category);
    }
}