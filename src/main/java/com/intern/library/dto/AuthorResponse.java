package com.intern.library.dto;

import lombok.Data;
import java.time.Instant;

@Data
public class AuthorResponse {
    private Long id;
    private String fullName;
    private String bio;
    private Instant createdAt;
}