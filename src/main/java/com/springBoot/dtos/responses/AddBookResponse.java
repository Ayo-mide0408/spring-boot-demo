package com.springBoot.dtos.responses;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class AddBookResponse {
    private String title;
    private String author;
    private String publisher;
    private double price;
}
