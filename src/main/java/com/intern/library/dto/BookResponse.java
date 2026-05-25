package com.intern.library.dto;

import lombok.Data;
import java.util.Set;

@Data
public class BookResponse {
    private Long id;
    private String title;
    private String isbn;
    private String authorName; // Simplificamos para mostrar apenas o nome
    private Integer totalCopies;
    private Integer availableCopies;
    private Set<String> categories;
}