package com.example.demo.Mappper;

import com.example.demo.dto.ProductSimpleDTO;
import com.example.demo.entity.ProductItem;

public class ProductSimpleDTOMapper {

    public static ProductSimpleDTO toDto(ProductItem p) {
        boolean outOfStock = p.getQuantity() == null || p.getQuantity() <= 0;

        return new ProductSimpleDTO(
                p.getId(),
                p.getTitle(),
                p.getImageUrl(),
                p.getPrice(),
                p.getOffer() != null ? p.getOffer() : false,  // isFeatured
                p.getActive() != null ? p.getActive() : true,
                p.getPercentage(),
                outOfStock
        );
    }
}
