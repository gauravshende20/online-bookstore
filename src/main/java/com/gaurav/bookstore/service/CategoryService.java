package com.gaurav.bookstore.service;

import com.gaurav.bookstore.dto.category.CategoryRequest;
import com.gaurav.bookstore.dto.category.CategoryResponse;
import java.util.List;

public interface CategoryService {

    CategoryResponse create(CategoryRequest request);

    List<CategoryResponse> getAll();

    CategoryResponse getById(Long id);
}

