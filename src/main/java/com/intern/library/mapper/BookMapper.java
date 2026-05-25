package com.intern.library.mapper;

import com.intern.library.dto.BookRequest;
import com.intern.library.dto.BookResponse;
import com.intern.library.entity.Book;
import com.intern.library.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(target = "author", ignore = true)
    @Mapping(target = "categories", ignore = true)
    @Mapping(target = "availableCopies", source = "totalCopies")
    Book toEntity(BookRequest request);

    @Mapping(target = "authorName", source = "author.fullName")
    @Mapping(target = "categories", expression = "java(mapCategories(entity))")
    BookResponse toResponse(Book entity);

    default Set<String> mapCategories(Book entity) {
        return entity.getCategories().stream()
                .map(Category::getName)
                .collect(Collectors.toSet());
    }
}