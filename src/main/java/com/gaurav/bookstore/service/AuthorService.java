package com.gaurav.bookstore.service;

import com.gaurav.bookstore.dto.author.AuthorRequest;
import com.gaurav.bookstore.dto.author.AuthorResponse;
import java.util.List;

public interface AuthorService {

    AuthorResponse create(AuthorRequest request);

    List<AuthorResponse> getAll();

    AuthorResponse getById(Long id);
}

