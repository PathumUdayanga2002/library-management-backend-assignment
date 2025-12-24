package com.library.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.library.backend.model.Book;

public interface BookRepository extends MongoRepository<Book,String>{

}
