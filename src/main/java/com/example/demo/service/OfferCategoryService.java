package com.example.demo.service;


import com.example.demo.dto.OfferCategoryAll;
import com.example.demo.dto.OfferCategoryDto;
import com.example.demo.entity.OfferCategory;
import com.example.demo.repository.OfferCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OfferCategoryService {
    private final OfferCategoryRepository repo;

    public OfferCategoryService(OfferCategoryRepository repo) {
        this.repo = repo;
    }

    public List<OfferCategoryDto> getAll() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public OfferCategoryDto getById(Long id) {
        OfferCategory c = repo.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
        return toDto(c);
    }

    public OfferCategoryDto create(OfferCategoryDto dto) {
        OfferCategory c = repo.save(toEntity(dto));
        return toDto(c);
    }

    public OfferCategoryDto update(Long id, OfferCategoryDto dto) {
        OfferCategory c = repo.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
        c.setName(dto.getName());
        c.setSlug(dto.getSlug());
        c.setImageUrl(dto.getImageUrl());
        c.setDisplayOrder(dto.getDisplayOrder());
        c.setActive(dto.getActive());
        return toDto(repo.save(c));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    private OfferCategoryDto toDto(OfferCategory c) {
        return new OfferCategoryDto(c.getId(), c.getName(), c.getSlug(), c.getImageUrl(), c.getDisplayOrder(), c.getActive());
    }

    private OfferCategory toEntity(OfferCategoryDto dto) {
        return OfferCategory.builder()
                .id(dto.getId())
                .name(dto.getName())
                .slug(dto.getSlug())
                .imageUrl(dto.getImageUrl())
                .displayOrder(dto.getDisplayOrder())
                .active(dto.getActive())
                .build();
    }
    public List<OfferCategoryAll> getAllActiveCategories() {
        return repo.findByActiveTrueOrderByDisplayOrderAsc()
                .stream()
                .map(cat -> new OfferCategoryAll(cat.getId(), cat.getName(), cat.getSlug()))
                .collect(Collectors.toList());
    }
}
