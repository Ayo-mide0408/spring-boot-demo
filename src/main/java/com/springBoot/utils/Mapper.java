package com.springBoot.utils;

import com.springBoot.data.models.Book;
import com.springBoot.dtos.requests.AddBookRequest;
import com.springBoot.dtos.responses.AddBookResponse;

public class Mapper {

    public static Book map(AddBookRequest addBookRequest) {
        Book book = new Book();
        book.setTitle(addBookRequest.getTitle());
        book.setAuthor(addBookRequest.getAuthor());
        book.setPublisher(addBookRequest.getPublisher());
        book.setPrice(addBookRequest.getPrice());
        return book;
    }

    public static AddBookResponse mapBook(Book book) {
        AddBookResponse addBookResponse = new AddBookResponse();
        addBookResponse.setTitle(book.getTitle());
        addBookResponse.setAuthor(book.getAuthor());
        addBookResponse.setPrice(book.getPrice());
        return addBookResponse;
    }
}
