package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.dto.book.BookRequest;
import com.gaurav.bookstore.dto.book.BookResponse;
import com.gaurav.bookstore.dto.book.BookSearchRequest;
import com.gaurav.bookstore.dto.common.PageResponse;
import com.gaurav.bookstore.entity.Book;
import com.gaurav.bookstore.exception.DuplicateResourceException;
import com.gaurav.bookstore.exception.ResourceNotFoundException;
import com.gaurav.bookstore.repository.AuthorRepository;
import com.gaurav.bookstore.repository.BookRepository;
import com.gaurav.bookstore.repository.CategoryRepository;
import com.gaurav.bookstore.service.BookService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public BookResponse create(BookRequest request) {
        if (bookRepository.existsByIsbn(request.isbn())) {
            throw new DuplicateResourceException("Book already exists with ISBN: " + request.isbn());
        }

        var book = buildBook(new Book(), request);
        var savedBook = bookRepository.save(book);

        return mapToResponse(savedBook);
    }

    @Override
    @Transactional
    public BookResponse update(Long id, BookRequest request) {
        var book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        if (!book.getIsbn().equals(request.isbn()) && bookRepository.existsByIsbn(request.isbn())) {
            throw new DuplicateResourceException("Book already exists with ISBN: " + request.isbn());
        }

        return mapToResponse(bookRepository.save(buildBook(book, request)));
    }

    @Override
    public BookResponse getById(Long id) {
        return bookRepository.findWithDetailsById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    @Override
    public PageResponse<BookResponse> search(BookSearchRequest request) {
        var page = request.page() == null ? 0 : request.page();
        var size = request.size() == null ? 10 : request.size();
        var sortBy = request.sortBy() == null || request.sortBy().isBlank() ? "title" : request.sortBy().toLowerCase(Locale.ROOT);
        var sortDir = request.sortDir() == null || request.sortDir().isBlank() ? "asc" : request.sortDir().toLowerCase(Locale.ROOT);

        var filtered = bookRepository.findAll().stream()
                .filter(book -> matchesKeyword(book, request.keyword()))
                .filter(book -> request.authorId() == null || request.authorId().equals(book.getAuthor().getId()))
                .filter(book -> request.categoryId() == null || request.categoryId().equals(book.getCategory().getId()))
                .filter(book -> request.minPrice() == null || book.getPrice().compareTo(request.minPrice()) >= 0)
                .filter(book -> request.maxPrice() == null || book.getPrice().compareTo(request.maxPrice()) <= 0)
                .sorted((left, right) -> compareBooks(left, right, sortBy, sortDir))
                .map(this::mapToResponse)
                .toList();

        var totalElements = filtered.size();
        var fromIndex = Math.min(page * size, totalElements);
        var toIndex = Math.min(fromIndex + size, totalElements);
        var content = filtered.subList(fromIndex, toIndex);
        var totalPages = size == 0 ? 0 : (int) Math.ceil((double) totalElements / size);

        return new PageResponse<>(page, size, totalElements, totalPages, content);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        var book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        bookRepository.delete(book);
    }

    private Book buildBook(Book book, BookRequest request) {
        var author = authorRepository.findById(request.authorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + request.authorId()));
        var category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.categoryId()));

        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        book.setDescription(request.description());
        book.setPrice(request.price());
        book.setStock(request.stock());
        book.setAuthor(author);
        book.setCategory(category);
        return book;
    }

    private BookResponse mapToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getDescription(),
                book.getPrice(),
                book.getStock(),
                book.getAuthor().getName(),
                book.getCategory().getName()
        );
    }

    private boolean matchesKeyword(Book book, String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return true;
        }

        var normalizedKeyword = keyword.toLowerCase(Locale.ROOT);
        return contains(book.getTitle(), normalizedKeyword)
                || contains(book.getDescription(), normalizedKeyword)
                || contains(book.getIsbn(), normalizedKeyword);
    }

    private boolean contains(String value, String keyword) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(keyword);
    }

    private int compareBooks(Book left, Book right, String sortBy, String sortDir) {
        int comparison = switch (sortBy) {
            case "price" -> left.getPrice().compareTo(right.getPrice());
            case "stock" -> left.getStock().compareTo(right.getStock());
            case "isbn" -> left.getIsbn().compareToIgnoreCase(right.getIsbn());
            default -> left.getTitle().compareToIgnoreCase(right.getTitle());
        };
        return "desc".equals(sortDir) ? comparison * -1 : comparison;
    }
}
