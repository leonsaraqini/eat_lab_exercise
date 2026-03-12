package com.example.emt_lab_exercise.model.dto;

import com.example.emt_lab_exercise.model.domain.*;
import java.time.LocalDateTime;
import java.util.List;

public record DisplayBookDto(
        Long id,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String name,
        Category category,
        Long authorId,
        String authorFullName,
        Condition state,
        Integer availableCopies
) {
    public static DisplayBookDto from(Book book) {
        return new DisplayBookDto(
                book.getId(),
                book.getCreatedAt(),
                book.getUpdatedAt(),
                book.getName(),
                book.getCategory(),
                book.getAuthor().getId(),
                book.getAuthor().getName() + " " + book.getAuthor().getSurname(),
                book.getState(),
                book.getAvailableCopies()
        );
    }

    public static List<DisplayBookDto> from(List<Book> books) {
        return books
                .stream()
                .map(DisplayBookDto::from)
                .toList();
    }
}
