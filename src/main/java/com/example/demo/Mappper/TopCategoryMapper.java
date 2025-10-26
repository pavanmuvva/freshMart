// src/main/java/com/example/demo/mapper/TopCategoryMapper.java
package com.example.demo.Mappper;

import com.example.demo.dto.topcategorieDto;
import com.example.demo.entity.topcategorie;

public class TopCategoryMapper {
    public static topcategorieDto toDto(topcategorie c) {
        if (c == null) return null;
        topcategorieDto d = new topcategorieDto();
        d.id = c.getId();
        d.name = c.getName();
        d.image = c.getImage();
        return d;
    }

    public static topcategorie toEntity(topcategorieDto d) {
        if (d == null) return null;
        topcategorie c = new topcategorie();
        c.setId(d.id);
        c.setName(d.name);
        c.setImage(d.image);
        return c;
    }

    public static void updateEntity(topcategorie existing, topcategorieDto d) {
        if (d.name != null) existing.setName(d.name);
        if (d.image != null) existing.setImage(d.image);
    }
}
