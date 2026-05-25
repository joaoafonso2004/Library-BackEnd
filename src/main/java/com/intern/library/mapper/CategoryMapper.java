package com.intern.library.mapper;

import com.intern.library.dto.CategoryRequest;
import com.intern.library.dto.CategoryResponse;
import com.intern.library.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category toEntity(CategoryRequest request);
    CategoryResponse toResponse(Category entity);
    void updateEntity(CategoryRequest request, @MappingTarget Category entity);
}