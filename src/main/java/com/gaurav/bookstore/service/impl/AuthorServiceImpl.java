package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.dto.author.AuthorRequest;
import com.gaurav.bookstore.dto.author.AuthorResponse;
import com.gaurav.bookstore.entity.Author;
import com.gaurav.bookstore.exception.DuplicateResourceException;
import com.gaurav.bookstore.exception.ResourceNotFoundException;
import com.gaurav.bookstore.repository.AuthorRepository;
import com.gaurav.bookstore.service.AuthorService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Override
    @Transactional
    public AuthorResponse create(AuthorRequest request) {
        authorRepository.findByNameIgnoreCase(request.name())
                .ifPresent(author -> {
                    throw new DuplicateResourceException("Author already exists with name: " + request.name());
                });

        var author = new Author();
        author.setName(request.name());
        author.setBiography(request.biography());

        return mapToResponse(authorRepository.save(author));
    }

    @Override
    public List<AuthorResponse> getAll() {
        return authorRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public AuthorResponse getById(Long id) {
        return authorRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }

    private AuthorResponse mapToResponse(Author author) {
        return new AuthorResponse(author.getId(), author.getName(), author.getBiography());
    }
}

