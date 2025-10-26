// src/main/java/com/example/demo/controller/TopCategoryController.java
package com.example.demo.controller;

import com.example.demo.Mappper.TopCategoryMapper;
import com.example.demo.dto.topcategorieDto;
import com.example.demo.entity.topcategorie;

import com.example.demo.service.topcategorieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin
@RestController
@RequestMapping("/api/top-categories")
public class topcategorieController {

    private final topcategorieService service;

    public topcategorieController(topcategorieService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<topcategorieDto> create(@Valid @RequestBody topcategorieDto dto) {
        topcategorie saved = service.create(TopCategoryMapper.toEntity(dto));
        topcategorieDto out = TopCategoryMapper.toDto(saved);
        return ResponseEntity.created(URI.create("/api/top-categories/" + out.id)).body(out);
    }

    @GetMapping
    public ResponseEntity<List<topcategorieDto>> list() {
        List<topcategorieDto> list = service.listAll().stream().map(TopCategoryMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<topcategorieDto> get(@PathVariable Long id) {
        topcategorie c = service.findById(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(TopCategoryMapper.toDto(c));
    }

    @PutMapping("/{id}")
    public ResponseEntity<topcategorieDto> update(@PathVariable Long id, @Valid @RequestBody topcategorieDto dto) {
        try {
            topcategorie updated = service.update(id, TopCategoryMapper.toEntity(dto));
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
