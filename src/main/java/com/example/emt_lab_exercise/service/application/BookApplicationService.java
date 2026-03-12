package com.example.emt_lab_exercise.service.application;

import com.example.emt_lab_exercise.model.domain.Category;
import com.example.emt_lab_exercise.model.dto.*;

import java.util.List;
import java.util.Optional;

public interface BookApplicationService {

    Optional<DisplayBookDto> findById(Long id);

    List<DisplayBookDto> findAll();

    DisplayBookDto create(CreateBookDto createBookDto);

    Optional<DisplayBookDto> update(Long id, UpdateBookDto updateBookDto);

    Optional<DisplayBookDto> deleteById(Long id);

    Optional<DisplayBookDto> markAsRented(Long id);

    List<DisplayBookDto> findAllByCategory(Category category);
}
