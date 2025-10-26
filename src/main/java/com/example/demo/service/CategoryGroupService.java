package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.entity.*;
import com.example.demo.repository.CategoryGroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryGroupService {

    private final CategoryGroupRepository repo;

    public CategoryGroupService(CategoryGroupRepository repo) {
        this.repo = repo;
    }

    /* ---------------- CRUD operations ---------------- */

    public List<CategoryGroupDto> getAllGroups() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public CategoryGroupDto getById(Long id) {
        CategoryGroup group = repo.findById(id).orElseThrow(() -> new RuntimeException("Group not found"));
        return toDto(group);
    }

    public CategoryGroupDto create(CategoryGroupDto dto) {
        CategoryGroup group = toEntity(dto);
        CategoryGroup saved = repo.save(group);
        return toDto(saved);
    }

    public CategoryGroupDto update(Long id, CategoryGroupDto dto) {
        CategoryGroup group = repo.findById(id).orElseThrow(() -> new RuntimeException("Group not found"));
        if (dto.getName() != null) group.setName(dto.getName());
        if (dto.getSlug() != null) group.setSlug(dto.getSlug());
        if (dto.getImageUrl() != null) group.setImageUrl(dto.getImageUrl());
        if (dto.getDisplayOrder() != null) group.setDisplayOrder(dto.getDisplayOrder());
        if (dto.getActive() != null) group.setActive(dto.getActive());
        CategoryGroup saved = repo.save(group);
        return toDto(saved);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    /* ---------------- Mapping helpers ---------------- */

    private CategoryGroupDto toDto(CategoryGroup group) {
        List<CategoryDto> categoryDtos = null;
        if (group.getCategories() != null) {
            categoryDtos = group.getCategories().stream()
                    .map(this::toCategoryDto)
                    .collect(Collectors.toList());
        }

        return CategoryGroupDto.builder()
                .id(group.getId())
                .name(group.getName())
                .slug(group.getSlug())
                .imageUrl(group.getImageUrl())
                .displayOrder(group.getDisplayOrder())
                .active(group.getActive())
                .categories(categoryDtos)
                .build();
    }

    private CategoryDto toCategoryDto(Category category) {
        List<ProductItemDto> productDtos = null;
        if (category.getProducts() != null) {
            productDtos = category.getProducts().stream()
                    .map(this::toProductDto)
                    .collect(Collectors.toList());
        }

        return CategoryDto.builder()
                .id(category.getId())
                .name(category.getName())
                .slug(category.getSlug())
                .imageUrl(category.getImageUrl())
                .displayOrder(category.getDisplayOrder())
                .active(category.getActive())
                .categoryGroupId(category.getCategoryGroup() != null ? category.getCategoryGroup().getId() : null)
                .products(productDtos)
                .build();
    }

    private ProductItemDto toProductDto(ProductItem product) {
        return ProductItemDto.builder()
                .id(product.getId())
                .title(product.getTitle())
                .imageUrl(product.getImageUrl())
                .price(product.getPrice())
                .offer(product.getOffer())
                .active(product.getActive())
                .percentage(product.getPercentage())
                .categoryId(product.getCategory() != null ? product.getCategory().getId() : null)
                .build();
    }

    private CategoryGroup toEntity(CategoryGroupDto dto) {
        CategoryGroup group = new CategoryGroup();
        group.setId(dto.getId());
        group.setName(dto.getName());
        group.setSlug(dto.getSlug());
        group.setImageUrl(dto.getImageUrl());
        group.setDisplayOrder(dto.getDisplayOrder());
        group.setActive(dto.getActive() == null ? true : dto.getActive());

        if (dto.getCategories() != null) {
            List<Category> categories = dto.getCategories().stream().map(catDto -> {
                Category category = new Category();
                category.setName(catDto.getName());
                category.setSlug(catDto.getSlug());
                category.setImageUrl(catDto.getImageUrl());
                category.setDisplayOrder(catDto.getDisplayOrder());
                category.setActive(catDto.getActive() == null ? true : catDto.getActive());
                category.setCategoryGroup(group);

                if (catDto.getProducts() != null) {
                    List<ProductItem> products = catDto.getProducts().stream().map(prodDto -> {
                        ProductItem product = new ProductItem();
                        product.setTitle(prodDto.getTitle());
                        product.setImageUrl(prodDto.getImageUrl());
                        product.setPrice(prodDto.getPrice());
                        product.setOffer(prodDto.getOffer());
                        product.setActive(prodDto.getActive() == null ? true : prodDto.getActive());
                        product.setPercentage(prodDto.getPercentage());
                        product.setCategory(category);
                        return product;
                    }).collect(Collectors.toList());
                    category.setProducts(products);
                }

                return category;
            }).collect(Collectors.toList());

            group.setCategories(categories);
        }

        return group;
    }
}
