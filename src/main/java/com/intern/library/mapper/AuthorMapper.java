package com.intern.library.mapper;

import com.intern.library.dto.AuthorRequest;
import com.intern.library.dto.AuthorResponse;
import com.intern.library.entity.Author;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    Author toEntity(AuthorRequest request);
    AuthorResponse toResponse(Author entity);
    void updateEntity(AuthorRequest request, @MappingTarget Author entity);
}