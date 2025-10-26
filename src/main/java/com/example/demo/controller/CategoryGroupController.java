package com.example.demo.controller;

import com.example.demo.dto.CategoryGroupDto;
import com.example.demo.service.CategoryGroupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/category-groups")
@CrossOrigin
public class CategoryGroupController {

    private final CategoryGroupService service;

    public CategoryGroupController(CategoryGroupService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CategoryGroupDto>> getAll() {
        return ResponseEntity.ok(service.getAllGroups());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryGroupDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<CategoryGroupDto> create(@RequestBody CategoryGroupDto dto) {
        CategoryGroupDto created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/category-groups/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryGroupDto> update(@PathVariable Long id, @RequestBody CategoryGroupDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
