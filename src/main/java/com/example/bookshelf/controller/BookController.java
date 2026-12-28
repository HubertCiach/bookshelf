package com.example.bookshelf.controller;

import com.example.bookshelf.model.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {

    @GetMapping("/api/books")
    public List<Book> getBooks() {
        return List.of(
                new Book(1L, "Hobbit", "J.R.R. Tolkien"),
                new Book(2L, "Solaris", "Stanisław Lem")
        );
    }
}
