package com.example.emt_lab_exercise.repository;

import com.example.emt_lab_exercise.model.domain.Book;
import com.example.emt_lab_exercise.model.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findAllByDeletedFalse();

    Optional<Book> findByIdAndDeletedFalse(Long id);

    List<Book> findAllByCategoryAndDeletedFalse(Category category);
}
