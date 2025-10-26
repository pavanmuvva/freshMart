package com.example.demo.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductItemDto {
    private Long id;
    private String title;
    private String imageUrl;
    private Double price;
    private Boolean offer;
    private Boolean active;
    private Integer percentage;
    private Long categoryId;
    private int quantity; // Added quantity
}
