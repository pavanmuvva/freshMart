package com.example.demo.controller;

import com.example.demo.dto.ProductItemDto;
import com.example.demo.dto.ProductSimpleDTO;
import com.example.demo.service.ProductItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductItemController {

    private final ProductItemService service;

    public ProductItemController(ProductItemService service) {
        this.service = service;
    }

    /* ---------------- CRUD ---------------- */

    @GetMapping("/product")
    public ResponseEntity<List<ProductItemDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<ProductItemDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping("/product")
    public ResponseEntity<ProductItemDto> create(@RequestBody ProductItemDto dto) {
        ProductItemDto created = service.create(dto);
        return ResponseEntity.created(URI.create("/api/product/" + created.getId())).body(created);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<ProductItemDto> update(@PathVariable Long id, @RequestBody ProductItemDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    /* ---------------- Listing / Grouped ---------------- */

    @GetMapping("/category-groups/{groupId}/products")
    public ResponseEntity<List<ProductSimpleDTO>> getProductsByCategoryGroupId(@PathVariable Long groupId) {
        return ResponseEntity.ok(service.getByCategoryGroupId(groupId));
    }

    @GetMapping("/category/{categoryId}/products")
    public ResponseEntity<List<ProductSimpleDTO>> getProductsByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(service.getByCategoryId(categoryId));
    }

    /* ---------------- Offer Products ---------------- */

    @GetMapping("/offers")
    public ResponseEntity<List<ProductSimpleDTO>> getAllOfferProducts() {
        return ResponseEntity.ok(service.getAllOfferProducts());
    }

    @GetMapping("/category/{categoryId}/offers")
    public ResponseEntity<List<ProductSimpleDTO>> getOfferProductsByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(service.getOfferProductsByCategoryId(categoryId));
    }
}
