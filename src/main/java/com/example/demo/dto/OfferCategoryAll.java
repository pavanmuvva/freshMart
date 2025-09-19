package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OfferCategoryAll {
    private Long id;
    private String name;
    private String slug;
}
