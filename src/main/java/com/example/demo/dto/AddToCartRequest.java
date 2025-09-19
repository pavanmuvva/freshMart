package com.example.demo.dto;

import lombok.Data;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Data
public class AddToCartRequest {
    @NotNull
    private Long productId;

    @Min(1)
    private Integer quantity = 1;
}
