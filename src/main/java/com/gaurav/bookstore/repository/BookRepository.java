package com.gaurav.bookstore.repository;

import com.gaurav.bookstore.entity.Book;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

    @EntityGraph(attributePaths = {"author", "category"})
    Optional<Book> findWithDetailsById(Long id);

    @EntityGraph(attributePaths = {"author", "category"})
    java.util.List<Book> findAll();

    boolean existsByIsbn(String isbn);
}

