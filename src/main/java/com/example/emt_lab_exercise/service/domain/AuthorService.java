package com.example.emt_lab_exercise.service.domain;

import com.example.emt_lab_exercise.model.domain.Author;

import java.util.Optional;

public interface AuthorService {
    Optional<Author> findById(Long id);
}
