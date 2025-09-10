package com.springBoot.data.models;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class Book {
    private String title;
    private String author;
    private String publisher;
    private double price;
}
