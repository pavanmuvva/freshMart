package com.example.demo.repository;

import com.example.demo.entity.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {

    List<ProductItem> findAllByOrderByIdAsc();
    List<ProductItem> findByActiveTrueOrderByIdAsc();
    List<ProductItem> findByCategoryIdOrderByIdAsc(Long categoryId);
    List<ProductItem> findByCategorySlugAndActiveTrueOrderByIdAsc(String slug);
    List<ProductItem> findByCategoryCategoryGroupIdOrderByIdAsc(Long groupId);

    // Offer products
    List<ProductItem> findByOfferTrueAndActiveTrueOrderByPercentageDesc();
    List<ProductItem> findByCategoryIdAndOfferTrueAndActiveTrueOrderByPercentageDesc(Long categoryId);
}
