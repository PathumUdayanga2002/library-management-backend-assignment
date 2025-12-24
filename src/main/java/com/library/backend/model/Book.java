package com.library.backend.model;

import org.springframework.data.mongodb.core.mapping.Document;

import org.springframework.data.annotation.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor



public class Book {
    @Id
    private String id;
    private String title;
    private String author;
    private Integer year;
    private String genre;
    private int copies;
   
}
