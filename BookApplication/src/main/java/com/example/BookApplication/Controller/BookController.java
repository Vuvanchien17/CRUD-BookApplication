package com.example.BookApplication.Controller;

import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Service.BookService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/v1")
public class BookController {
    // Dependency Injection
    public final BookService bookService;


    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    // API thêm sách 
    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book saveBook = bookService.addBook(book);
        return ResponseEntity.ok(saveBook);
    }


    // API lấy sách theo tên 
    @GetMapping("/books/name/{bookName}")
    public ResponseEntity<Book> getBookByName(@PathVariable String bookName) {
        // Book bookByName = this.bookService.getBookByName(bookName);
        return this.bookService.getBookByName(bookName)
            .map(ResponseEntity::ok) // nếu có dữ liệu → 200 OK
            .orElseGet(() -> ResponseEntity.notFound().build());
    }


    // API lấy sách theo id
    @GetMapping("/books/id/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable("id") Integer id) {
        return this.bookService.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    

    //  API lấy tất cả sách
    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBook() {
        return this.bookService.getAllBook()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    // API cập nhật sách theo id
    @PutMapping("/books/{id}")
    public ResponseEntity<Book> updateBookById(@PathVariable Integer id, @RequestBody Book book) {
        return this.bookService.updateBook(id, book)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    // API xóa sách theo id
    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBookById(@PathVariable Integer id) {
        this.bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
    
}
