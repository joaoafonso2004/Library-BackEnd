package com.intern.library.service;

import com.intern.library.dto.AuthorRequest;
import com.intern.library.dto.AuthorResponse;
import java.util.List;

public interface AuthorService {
    List<AuthorResponse> findAll();
    AuthorResponse create(AuthorRequest request);
}