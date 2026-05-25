package com.intern.library.service;

import com.intern.library.dto.BookRequest;
import com.intern.library.dto.BookResponse;
import java.util.List;

public interface BookService {
    List<BookResponse> findAll();
    BookResponse create(BookRequest request);
}