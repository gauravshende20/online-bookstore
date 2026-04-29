package com.gaurav.bookstore.service;

import com.gaurav.bookstore.dto.book.BookRequest;
import com.gaurav.bookstore.dto.book.BookResponse;
import com.gaurav.bookstore.dto.book.BookSearchRequest;
import com.gaurav.bookstore.dto.common.PageResponse;

public interface BookService {

    BookResponse create(BookRequest request);

    BookResponse update(Long id, BookRequest request);

    BookResponse getById(Long id);

    PageResponse<BookResponse> search(BookSearchRequest request);

    void delete(Long id);
}
