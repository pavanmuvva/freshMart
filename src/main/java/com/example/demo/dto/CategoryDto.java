package com.example.demo.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryDto {
    private Long id;
    private String name;
    private String slug;
    private String imageUrl;
    private Integer displayOrder; // ✅ add this
    private Boolean active;
    private Long categoryGroupId;
    private List<ProductItemDto> products;
}
