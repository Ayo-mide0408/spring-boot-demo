package com.springBoot.controllers;

import com.springBoot.dtos.requests.AddBookRequest;
import com.springBoot.dtos.responses.AddBookResponse;
import com.springBoot.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class BookStoreController {
    private final BookService bookService;

    @Autowired
    public BookStoreController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/book")
    public AddBookResponse saveBook(@RequestBody AddBookRequest addBookRequest){
        return bookService.saveBook(addBookRequest);
    }
}
