package com.example.demo.service;

import com.example.demo.dto.ProductItemDto;
import com.example.demo.dto.ProductSimpleDTO;
import com.example.demo.entity.OfferCategory;
import com.example.demo.entity.OfferProductItem;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.repository.OfferCategoryRepository;
import com.example.demo.repository.OfferProductItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OfferProductItemService {

    private final OfferProductItemRepository productRepo;
    private final OfferCategoryRepository categoryRepo;

    public OfferProductItemService(OfferProductItemRepository productRepo, OfferCategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    /* ---------------- mapping helpers ---------------- */

    private ProductItemDto toDto(OfferProductItem p) {
        OfferCategory c = p.getCategory();
        return new ProductItemDto(
                p.getId(),
                p.getTitle(),
                p.getImageUrl(),
                p.getPrice() == null ? 0.0 : p.getPrice(),
                p.getOffer() == null ? false : p.getOffer(),
                p.getActive() == null ? true : p.getActive(),
                p.getCategory().getId()

        );
    }

    private ProductSimpleDTO toSimple(OfferProductItem p) {
        Long id = p.getId();
        String title = p.getTitle();
        String imageUrl = p.getImageUrl();
        Double price = p.getPrice() == null ? 0.0 : p.getPrice();
        Boolean isFeatured = p.getOffer() == null ? false : p.getOffer();
        Boolean active = p.getActive() == null ? true : p.getActive();
        int percentage = p.getPercentage(); // replace with real calculation if you have originalPrice or discount info

        return new ProductSimpleDTO(id, title, imageUrl, price, isFeatured, active, percentage);
    }

    /* ---------------- CRUD used by /api/product endpoints ---------------- */

    public List<ProductItemDto> getAll() {
        List<OfferProductItem> list = productRepo.findAllByOrderByIdAsc();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }

    public ProductItemDto getById(Long id) {
        OfferProductItem p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return toDto(p);
    }

    @Transactional
    public ProductItemDto create(ProductItemDto dto) {
        OfferProductItem p = new OfferProductItem();
        p.setTitle(dto.getTitle());
        p.setImageUrl(dto.getImageUrl());
        p.setPrice(dto.getPrice() == null ? 0.0 : dto.getPrice());
        p.setOffer(dto.getOffer() == null ? false : dto.getOffer());
        p.setActive(dto.getActive() == null ? true : dto.getActive());
        p.setPercentage(dto.getPercentage());

        if (dto.getCategoryId() != null) {
            OfferCategory cat = categoryRepo.findById(dto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + dto.getCategoryId()));
            p.setCategory(cat);
        }

        OfferProductItem saved = productRepo.save(p);
        return toDto(saved);
    }

    @Transactional
    public ProductItemDto update(Long id, ProductItemDto dto) {
        OfferProductItem p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        // Update fields (treat incoming nulls as "no-change"; adapt to strict PUT semantics if needed)
        if (dto.getTitle() != null) p.setTitle(dto.getTitle());
        if (dto.getImageUrl() != null) p.setImageUrl(dto.getImageUrl());
        if (dto.getPrice() != null) p.setPrice(dto.getPrice());
        if (dto.getOffer() != null) p.setOffer(dto.getOffer());
        if (dto.getActive() != null) p.setActive(dto.getActive());

        if (dto.getCategoryId() != null) {
            OfferCategory cat = categoryRepo.findById(dto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + dto.getCategoryId()));
            p.setCategory(cat);
        }

        OfferProductItem saved = productRepo.save(p);
        return toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        // soft delete: mark active = false
        OfferProductItem p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        p.setActive(false);
        productRepo.save(p);
    }

    /* ---------------- listing / grouped endpoints ---------------- */

    /**
     * Returns list of simple DTOs for a category id.
     */
    public List<ProductSimpleDTO> getByCategoryId(Long categoryId) {
        return productRepo.findByCategoryIdOrderByIdAsc(categoryId)
                .stream().map(this::toSimple).collect(Collectors.toList());
    }

    /**
     * Returns list of simple DTOs for a category slug.
     */
    public List<ProductSimpleDTO> getByCategorySlug(String slug) {
        return productRepo.findByCategorySlugAndActiveTrueOrderByIdAsc(slug)
                .stream().map(this::toSimple).collect(Collectors.toList());
    }

    /**
     * Returns grouped shape: { all: [...], slug1: [...], slug2: [...] }
     */
    public Map<String, List<ProductSimpleDTO>> getGroupedProducts() {
        List<OfferProductItem> allProducts = productRepo.findByActiveTrueOrderByIdAsc();

        // group by category slug (preserve insertion order)
        Map<String, List<ProductSimpleDTO>> grouped = allProducts.stream()
                .filter(p -> p.getCategory() != null && p.getCategory().getSlug() != null)
                .collect(Collectors.groupingBy(
                        p -> p.getCategory().getSlug(),
                        LinkedHashMap::new,
                        Collectors.mapping(this::toSimple, Collectors.toList())
                ));

        // "all" flattened list
        List<ProductSimpleDTO> allList = allProducts.stream().map(this::toSimple).collect(Collectors.toList());

        Map<String, List<ProductSimpleDTO>> result = new LinkedHashMap<>();
        result.put("all", allList);
        result.putAll(grouped);
        return result;
    }
}
