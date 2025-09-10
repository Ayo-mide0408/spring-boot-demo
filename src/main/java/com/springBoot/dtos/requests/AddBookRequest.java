package com.springBoot.dtos.requests;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class AddBookRequest {
    private String title;
    private String author;
    private String publisher;
    private double price;
}


