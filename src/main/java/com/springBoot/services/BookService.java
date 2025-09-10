package com.springBoot.services;

import com.springBoot.data.models.Book;
import com.springBoot.data.repositories.BookRepository;
import com.springBoot.dtos.requests.AddBookRequest;
import com.springBoot.dtos.responses.AddBookResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.springBoot.utils.Mapper.map;
import static com.springBoot.utils.Mapper.mapBook;

@Service
public class BookService {
    private final BookRepository bookRepository;

    @Autowired
    BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public AddBookResponse saveBook(AddBookRequest addBookRequest) {
        Book book = map(addBookRequest);
        bookRepository.saveBook(book);
        AddBookResponse addBookResponse = mapBook(book);
        return addBookResponse;
    }
}
