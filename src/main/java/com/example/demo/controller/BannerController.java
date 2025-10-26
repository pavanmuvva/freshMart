// src/main/java/com/example/demo/controller/BannerController.java
package com.example.demo.controller;

import com.example.demo.dto.BannerDto;
import com.example.demo.dto.BannerMapper;
import com.example.demo.entity.Banner;

import com.example.demo.service.BannerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin
@RestController
@RequestMapping("/api/banners")
public class BannerController {

    private final BannerService service;

    public BannerController(BannerService service) {
        this.service = service;
    }

    // Create
    @PostMapping
    public ResponseEntity<BannerDto> create(@Valid @RequestBody BannerDto dto) {
        Banner entity = BannerMapper.toEntity(dto);
        Banner created = service.create(entity);
        return ResponseEntity.ok(BannerMapper.toDto(created));
    }

    // Read all
    @GetMapping
    public ResponseEntity<List<BannerDto>> list() {
        List<BannerDto> list = service.listAll().stream().map(BannerMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    // Read one
    @GetMapping("/{id}")
    public ResponseEntity<BannerDto> get(@PathVariable Long id) {
        return service.findById(id)
                .map(b -> ResponseEntity.ok(BannerMapper.toDto(b)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update (full/partial via DTO fields)
    @PutMapping("/{id}")
    public ResponseEntity<BannerDto> update(@PathVariable Long id, @RequestBody BannerDto dto) {
        Banner existing = service.findById(id).orElse(null);
        if (existing == null) return ResponseEntity.notFound().build();
        BannerMapper.updateEntity(existing, dto);
        Banner saved = service.update(id, existing);
        return ResponseEntity.ok(BannerMapper.toDto(saved));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
