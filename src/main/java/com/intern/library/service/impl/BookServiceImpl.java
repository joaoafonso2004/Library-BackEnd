package com.intern.library.service.impl;

import com.intern.library.dto.BookRequest;
import com.intern.library.dto.BookResponse;
import com.intern.library.entity.Author;
import com.intern.library.entity.Book;
import com.intern.library.entity.Category;
import com.intern.library.mapper.BookMapper;
import com.intern.library.repository.AuthorRepository;
import com.intern.library.repository.BookRepository;
import com.intern.library.repository.CategoryRepository;
import com.intern.library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final BookMapper bookMapper;

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> findAll() {
        return bookRepository.findAll().stream()
                .map(bookMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BookResponse create(BookRequest request) {
        // Buscar autor
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));

        // Buscar categorias
        List<Category> categories = categoryRepository.findAllById(request.getCategoryIds());

        Book book = bookMapper.toEntity(request);
        book.setAuthor(author);
        book.setCategories(new HashSet<>(categories));

        return bookMapper.toResponse(bookRepository.save(book));
    }
}