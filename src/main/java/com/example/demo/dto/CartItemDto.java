package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemDto {
    private Long id;
    private Long userId;
    private Long productId;
    private String productTitle;
    private String productImageUrl;
    private Double unitPrice;
    private Integer quantity;
    private Double totalPrice;
    private Boolean active;
}
