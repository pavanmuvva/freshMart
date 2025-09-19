package com.example.demo.dto;

import lombok.*;

@Data
@NoArgsConstructor
public class ProductItemDto {
    private Long id;
    private String title;
    private String imageUrl;
    private Double price;
    private Boolean offer;
    private Boolean active;
    private int percentage;

    private Long categoryId;

    public ProductItemDto(Long id, String title, String imageUrl, Double price, Boolean isFeatured, Boolean active, int percentage) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
        this.price = price;
        this.offer = isFeatured;
        this.active = active;
        this.percentage = percentage;
    }

    public ProductItemDto(Long id, String title, String imageUrl, Double price, Boolean isFeatured, Boolean active, Long categoryId) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
        this.price = price;
        this.offer = isFeatured;
        this.active = active;
        this.categoryId = categoryId;
    }


    // just the id
}
