package com.example.BookApplication.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Repository.BookRepository;

@Service
public class BookService {
    public final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    public Book addBook(Book book) {
        return this.bookRepository.save(book);
    }

    public Optional<Book> getBookByName(String bookName) {
        return Optional.ofNullable(this.bookRepository.findByTitle(bookName));
    }

    public Optional<Book> getById(Integer id) {
        return this.bookRepository.findById(id);
    }

    public Optional<List<Book>> getAllBook() {
        return Optional.ofNullable(this.bookRepository.findAll());
    }

    public Optional<Book> updateBook(Integer id, Book book) {
       Optional<Book> updateBook = this.bookRepository.findById(id);
       return updateBook.map(existingBook -> {
            existingBook.setAuthor(book.getAuthor());
            existingBook.setGenre(book.getGenre());
            existingBook.setTitle(book.getTitle());
            return this.bookRepository.save(existingBook);
       });         

    }

    public void deleteBook(Integer id) {
        Book deleteBook = this.bookRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
        this.bookRepository.delete(deleteBook);
    }

}
