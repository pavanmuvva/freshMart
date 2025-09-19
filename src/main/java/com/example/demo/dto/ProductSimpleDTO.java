package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Simple shape used for the grouped/list endpoints: { id, title, price }
 */
@Data
@AllArgsConstructor
public class ProductSimpleDTO {
    private Long id;
    private String title;
    private String imageUrl;
    private Double price;
    private Boolean isFeatured;
    private Boolean active;
    private int percentage;

}




