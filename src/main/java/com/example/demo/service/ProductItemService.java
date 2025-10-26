package com.example.demo.service;

import com.example.demo.dto.ProductItemDto;
import com.example.demo.dto.ProductSimpleDTO;
import com.example.demo.entity.Category;
import com.example.demo.entity.ProductItem;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductItemService {

    private final ProductItemRepository productRepo;
    private final CategoryRepository categoryRepo;

    public ProductItemService(ProductItemRepository productRepo, CategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    private ProductItemDto toDto(ProductItem p) {
        Long categoryId = p.getCategory() != null ? p.getCategory().getId() : null;
        return ProductItemDto.builder()
                .id(p.getId())
                .title(p.getTitle())
                .imageUrl(p.getImageUrl())
                .price(p.getPrice())
                .offer(p.getOffer())
                .active(p.getActive())
                .percentage(p.getPercentage())
                .categoryId(categoryId)
                .quantity(p.getQuantity())
                .build();
    }

    private ProductSimpleDTO toSimple(ProductItem p) {
        boolean outOfStock = p.getQuantity() == null || p.getQuantity() <= 0;
        return new ProductSimpleDTO(
                p.getId(),
                p.getTitle(),
                p.getImageUrl(),
                p.getPrice(),
                p.getOffer() != null ? p.getOffer() : false,
                p.getActive() != null ? p.getActive() : true,
                p.getPercentage(),
                outOfStock
        );
    }

    /* ---------------- CRUD ---------------- */

    public List<ProductItemDto> getAll() {
        return productRepo.findAllByOrderByIdAsc().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ProductItemDto getById(Long id) {
        ProductItem p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return toDto(p);
    }

    @Transactional
    public ProductItemDto create(ProductItemDto dto) {
        ProductItem p = new ProductItem();
        p.setTitle(dto.getTitle());
        p.setImageUrl(dto.getImageUrl());
        p.setPrice(dto.getPrice() == null ? 0.0 : dto.getPrice());
        p.setOffer(dto.getOffer() == null ? false : dto.getOffer());
        p.setActive(dto.getActive() == null ? true : dto.getActive());
        p.setPercentage(dto.getPercentage());
        p.setQuantity(dto.getQuantity());

        if (dto.getCategoryId() != null) {
            Category c = categoryRepo.findById(dto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + dto.getCategoryId()));
            p.setCategory(c);
        }

        ProductItem saved = productRepo.save(p);
        return toDto(saved);
    }

    @Transactional
    public ProductItemDto update(Long id, ProductItemDto dto) {
        ProductItem p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (dto.getTitle() != null) p.setTitle(dto.getTitle());
        if (dto.getImageUrl() != null) p.setImageUrl(dto.getImageUrl());
        if (dto.getPrice() != null) p.setPrice(dto.getPrice());
        if (dto.getOffer() != null) p.setOffer(dto.getOffer());
        if (dto.getActive() != null) p.setActive(dto.getActive());
        if (dto.getPercentage() != 0) p.setPercentage(dto.getPercentage());
        if (dto.getPercentage() != null) {
            p.setPercentage(dto.getPercentage());
        }


        if (dto.getCategoryId() != null) {
            Category c = categoryRepo.findById(dto.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + dto.getCategoryId()));
            p.setCategory(c);
        }

        ProductItem saved = productRepo.save(p);
        return toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        ProductItem p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        p.setActive(false);
        productRepo.save(p);
    }

    /* ---------------- Listing / Grouping ---------------- */

    public List<ProductSimpleDTO> getByCategoryId(Long categoryId) {
        return productRepo.findByCategoryIdOrderByIdAsc(categoryId).stream()
                .map(this::toSimple).collect(Collectors.toList());
    }

    public List<ProductSimpleDTO> getByCategoryGroupId(Long groupId) {
        return productRepo.findByCategoryCategoryGroupIdOrderByIdAsc(groupId).stream()
                .map(this::toSimple).collect(Collectors.toList());
    }

    /* ---------------- Offer Products ---------------- */

    public List<ProductSimpleDTO> getAllOfferProducts() {
        return productRepo.findByOfferTrueAndActiveTrueOrderByPercentageDesc().stream()
                .map(this::toSimple).collect(Collectors.toList());
    }

    public List<ProductSimpleDTO> getOfferProductsByCategoryId(Long categoryId) {
        return productRepo.findByCategoryIdAndOfferTrueAndActiveTrueOrderByPercentageDesc(categoryId).stream()
                .map(this::toSimple).collect(Collectors.toList());
    }
}
