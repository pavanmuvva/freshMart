// src/main/java/com/example/demo/dto/TopCategoryDto.java
package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class topcategorieDto {
    public Long id;

    @NotBlank
    public String name;

    @NotBlank
    public String image;
}
