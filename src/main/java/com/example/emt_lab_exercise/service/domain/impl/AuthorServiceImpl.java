package com.example.emt_lab_exercise.service.domain.impl;

import java.util.Optional;

import com.example.emt_lab_exercise.model.domain.Author;
import com.example.emt_lab_exercise.repository.AuthorRepository;
import com.example.emt_lab_exercise.service.domain.AuthorService;
import org.springframework.stereotype.Service;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public Optional<Author> findById(Long id) {
        return authorRepository.findById(id);
    }
}
