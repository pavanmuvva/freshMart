package com.example.demo.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProductDetailMappingDto {
    private Long id;
    private String userId;
    private String productId;
    private int quantity;
    private boolean outOfStock;
}
