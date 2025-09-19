package com.example.demo.repository;


import com.example.demo.entity.OfferProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OfferProductItemRepository extends JpaRepository<OfferProductItem, Long> {
    // All products (ordered)
    List<OfferProductItem> findAllByOrderByIdAsc();

    // Active products only
    List<OfferProductItem> findByActiveTrueOrderByIdAsc();

    // Products by category id (active)


    List<OfferProductItem> findByCategoryIdOrderByIdAsc(Long categoryId);

    // Products by category slug (active) - Spring Data supports nested property
    List<OfferProductItem> findByCategorySlugAndActiveTrueOrderByIdAsc(String slug);


}
