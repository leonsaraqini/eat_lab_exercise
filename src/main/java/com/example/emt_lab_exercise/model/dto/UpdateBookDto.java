package com.example.emt_lab_exercise.model.dto;

import com.example.emt_lab_exercise.model.domain.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record UpdateBookDto(

        @NotBlank(message = "Book name is required.")
        String name,

        @NotNull(message = "Book category is required.")
        Category category,

        @NotNull(message = "Author id is required.")
        Long authorId,

        @NotNull(message = "Book state is required.")
        Condition state,

        @NotNull(message = "Available copies are required.")
        @Min(value = 0, message = "Available copies cannot be negative.")
        Integer availableCopies
) {
    public Book toBook(Author author) {
        return new Book(name, category, author, state, availableCopies);
    }
}
