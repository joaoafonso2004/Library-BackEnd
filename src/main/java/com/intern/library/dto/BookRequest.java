package com.intern.library.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.Set;

@Data
public class BookRequest {
    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "ISBN is required")
    private String isbn;

    @NotNull(message = "Author ID is required")
    private Long authorId;

    @Min(value = 1, message = "Total copies must be at least 1")
    private Integer totalCopies;

    private Set<Long> categoryIds;
}