package com.example.demo.controller;


import com.example.demo.dto.OfferCategoryAll;
import com.example.demo.dto.OfferCategoryDto;
import com.example.demo.service.OfferCategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin
public class OfferCategoryController {
    private final OfferCategoryService service;

    public OfferCategoryController(OfferCategoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<OfferCategoryDto> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public OfferCategoryDto getById(@PathVariable Long id) { return service.getById(id); }
    // GET /api/categories
    @GetMapping("/categories")
    public List<OfferCategoryAll> getCategories() {
        return service.getAllActiveCategories();
    }
    @PostMapping
    public OfferCategoryDto create(@RequestBody OfferCategoryDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public OfferCategoryDto update(@PathVariable Long id, @RequestBody OfferCategoryDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
