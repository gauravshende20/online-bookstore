package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.dto.category.CategoryRequest;
import com.gaurav.bookstore.dto.category.CategoryResponse;
import com.gaurav.bookstore.entity.Category;
import com.gaurav.bookstore.exception.DuplicateResourceException;
import com.gaurav.bookstore.exception.ResourceNotFoundException;
import com.gaurav.bookstore.repository.CategoryRepository;
import com.gaurav.bookstore.service.CategoryService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public CategoryResponse create(CategoryRequest request) {
        categoryRepository.findByNameIgnoreCase(request.name())
                .ifPresent(category -> {
                    throw new DuplicateResourceException("Category already exists with name: " + request.name());
                });

        var category = new Category();
        category.setName(request.name());
        category.setDescription(request.description());
        return mapToResponse(categoryRepository.save(category));
    }

    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public CategoryResponse getById(Long id) {
        return categoryRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    private CategoryResponse mapToResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName(), category.getDescription());
    }
}

