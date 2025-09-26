package com.example.BookApplication.Repository;

import java.util.List;
// import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookApplication.Entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
    public Book findByTitle(String title);
    public List<Book> findAll();
    // public Optional<Book> findById(Integer id);
    // public Void deleteById(String id);
    // public Book save(Book book);
}
