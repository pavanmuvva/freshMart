// src/main/java/com/example/demo/mapper/TopCategoryMapper.java
package com.example.demo.Mappper;

import com.example.demo.dto.TopCategoryDto;
import com.example.demo.entity.TopCategory;

public class TopCategoryMapper {
    public static TopCategoryDto toDto(TopCategory c) {
        if (c == null) return null;
        TopCategoryDto d = new TopCategoryDto();
        d.id = c.getId();
        d.name = c.getName();
        d.image = c.getImage();
        return d;
    }

    public static TopCategory toEntity(TopCategoryDto d) {
        if (d == null) return null;
        TopCategory c = new TopCategory();
        c.setId(d.id);
        c.setName(d.name);
        c.setImage(d.image);
        return c;
    }

    public static void updateEntity(TopCategory existing, TopCategoryDto d) {
        if (d.name != null) existing.setName(d.name);
        if (d.image != null) existing.setImage(d.image);
    }
}
