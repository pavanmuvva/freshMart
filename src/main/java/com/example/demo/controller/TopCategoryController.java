// src/main/java/com/example/demo/controller/TopCategoryController.java
package com.example.demo.controller;

import com.example.demo.Mappper.TopCategoryMapper;
import com.example.demo.dto.TopCategoryDto;
import com.example.demo.entity.TopCategory;

import com.example.demo.service.TopCategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin
@RestController
@RequestMapping("/api/top-categories")
public class TopCategoryController {

    private final TopCategoryService service;

    public TopCategoryController(TopCategoryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TopCategoryDto> create(@Valid @RequestBody TopCategoryDto dto) {
        TopCategory saved = service.create(TopCategoryMapper.toEntity(dto));
        TopCategoryDto out = TopCategoryMapper.toDto(saved);
        return ResponseEntity.created(URI.create("/api/top-categories/" + out.id)).body(out);
    }

    @GetMapping
    public ResponseEntity<List<TopCategoryDto>> list() {
        List<TopCategoryDto> list = service.listAll().stream().map(TopCategoryMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopCategoryDto> get(@PathVariable Long id) {
        TopCategory c = service.findById(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(TopCategoryMapper.toDto(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopCategoryDto> update(@PathVariable Long id, @Valid @RequestBody TopCategoryDto dto) {
        try {
            TopCategory updated = service.update(id, TopCategoryMapper.toEntity(dto));
            return ResponseEntity.ok(TopCategoryMapper.toDto(updated));
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.findById(id) == null) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
