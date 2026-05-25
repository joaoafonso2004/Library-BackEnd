package com.intern.library.service;

import com.intern.library.dto.CategoryRequest;
import com.intern.library.dto.CategoryResponse;
import java.util.List;

public interface CategoryService {
    List<CategoryResponse> findAll();
    CategoryResponse create(CategoryRequest request);
}