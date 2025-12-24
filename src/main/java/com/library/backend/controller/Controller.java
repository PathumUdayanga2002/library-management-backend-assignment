package com.library.backend.controller;


import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.library.backend.services.BookService;

import com.library.backend.model.Book;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;


@RestController
@RequestMapping("/api/books")
@CrossOrigin("*")

public class Controller {
    private final BookService bookService;
    public Controller(BookService bookService){
        this.bookService=bookService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public List<Book> getBooks(){
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public Book getBookById(@PathVariable String id){
        return bookService.getBook(id);
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Book updateBooks(@PathVariable String id, @RequestBody Book book){
        return bookService.updateBook(id, book);
        
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteBook(@PathVariable String id){
        bookService.deleteBook(id);

        return "Book deleted successfully";
    }
}
