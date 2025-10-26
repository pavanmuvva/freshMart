package com.example.demo.service;

import com.example.demo.dto.CategoryDto;
import com.example.demo.entity.Category;
import com.example.demo.entity.CategoryGroup;
import com.example.demo.repository.CategoryGroupRepository;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository repo;
    private final CategoryGroupRepository groupRepo;

    public CategoryService(CategoryRepository repo, CategoryGroupRepository groupRepo) {
        this.repo = repo;
        this.groupRepo = groupRepo;
    }

    public List<CategoryDto> getAll() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public CategoryDto getById(Long id) {
        Category c = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return toDto(c);
    }

    @Transactional
    public CategoryDto create(CategoryDto dto) {
        Category c = new Category();
        c.setName(dto.getName());
        c.setSlug(dto.getSlug());
        c.setImageUrl(dto.getImageUrl());
        c.setDisplayOrder(dto.getDisplayOrder());
        c.setActive(dto.getActive() == null ? true : dto.getActive());

        if (dto.getCategoryGroupId() != null) {
            CategoryGroup g = groupRepo.findById(dto.getCategoryGroupId())
                    .orElseThrow(() -> new ResourceNotFoundException("Group not found"));
            c.setCategoryGroup(g);
        }

        Category saved = repo.save(c);
        return toDto(saved);
    }

    @Transactional
    public CategoryDto update(Long id, CategoryDto dto) {
        Category c = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        if (dto.getName() != null) c.setName(dto.getName());
        if (dto.getSlug() != null) c.setSlug(dto.getSlug());
        if (dto.getImageUrl() != null) c.setImageUrl(dto.getImageUrl());
        if (dto.getDisplayOrder() != null) c.setDisplayOrder(dto.getDisplayOrder());
        if (dto.getActive() != null) c.setActive(dto.getActive());

        Category saved = repo.save(c);
        return toDto(saved);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    private CategoryDto toDto(Category c) {
        return CategoryDto.builder()
                .id(c.getId())
                .name(c.getName())
                .slug(c.getSlug())
                .imageUrl(c.getImageUrl())
                .displayOrder(c.getDisplayOrder())
                .active(c.getActive())
                .categoryGroupId(c.getCategoryGroup() != null ? c.getCategoryGroup().getId() : null)
                .products(c.getProducts() != null ?
                        c.getProducts().stream().map(p -> com.example.demo.dto.ProductItemDto.builder()
                                .id(p.getId())
                                .title(p.getTitle())
                                .imageUrl(p.getImageUrl())
                                .price(p.getPrice())
                                .offer(p.getOffer())
                                .active(p.getActive())
                                .percentage(p.getPercentage())
                                .categoryId(c.getId())
                                .build()
                        ).collect(Collectors.toList()) : null)
                .build();
    }
}
