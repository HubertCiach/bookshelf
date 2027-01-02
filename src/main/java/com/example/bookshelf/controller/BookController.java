package com.example.bookshelf.controller;

import com.example.bookshelf.model.Book;
import com.example.bookshelf.repository.BookRepository;
import com.example.bookshelf.service.BookService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getBooks() {
        return bookService.getBooks();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book addBook(@Valid       @RequestBody BookRequest request) {
        return bookService.addBook(request.title(), request.author());
    }

    public record BookRequest(

            @NotBlank(message = "title can't be blank")
            @Size(max = 225)
            String title,

            @NotBlank(message = "Author can't be blank")
            @Size(max = 225)
            String author) {
    }
}
