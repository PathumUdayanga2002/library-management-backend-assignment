package com.library.backend.services;

import org.springframework.stereotype.Service;

import com.library.backend.repository.BookRepository;
import java.util.List;


import com.library.backend.model.Book;
@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo){
        this.repo=repo;
    }


    public Book addBook(Book book){
        return repo.save(book);
    }

    public List<Book> getAllBooks(){
        return repo.findAll();
    }

    public Book getBook(String id){
        return repo.findById(id)
        .orElseThrow(()-> new RuntimeException("Book not found with id: " + id) );
    }

    public Book updateBook(String id,Book updatedBook){
        Book exsistingBook= repo.findById(id)
        .orElseThrow(()-> new RuntimeException("Book not found with id: " + id) );

        exsistingBook.setTitle(updatedBook.getTitle());
        exsistingBook.setAuthor(updatedBook.getAuthor());
        exsistingBook.setYear(updatedBook.getYear());
        exsistingBook.setGenre(updatedBook.getGenre());
        exsistingBook.setCopies(updatedBook.getCopies());
        return repo.save(exsistingBook);
    }

    public void deleteBook(String id){
        repo.deleteById(id);
    }
}
