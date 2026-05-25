package com.intern.library.dto;

import lombok.Data;
import java.time.Instant;

@Data
public class CategoryResponse {
    private Long id;
    private String name;
    private Instant createdAt;
}