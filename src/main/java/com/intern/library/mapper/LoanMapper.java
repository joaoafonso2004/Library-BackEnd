package com.intern.library.mapper;

import com.intern.library.dto.LoanResponse;
import com.intern.library.entity.Loan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LoanMapper {

    @Mapping(target = "bookTitle", source = "book.title")
    @Mapping(target = "userEmail", source = "user.email")
    LoanResponse toResponse(Loan entity);
}