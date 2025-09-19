package com.example.demo.controller;

import com.example.demo.dto.ProductItemDto;
import com.example.demo.dto.ProductSimpleDTO;
import com.example.demo.service.OfferProductItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OfferProductItemController {

    private final OfferProductItemService service;

    public OfferProductItemController(OfferProductItemService service) {
        this.service = service;
    }

    // ---------------- CRUD for ProductItem (base: /api/product) ----------------

    @GetMapping("/product")
    public ResponseEntity<List<ProductItemDto>> getAll() {
        List<ProductItemDto> list = service.getAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<ProductItemDto> getById(@PathVariable Long id) {
        ProductItemDto dto = service.getById(id);
        return ResponseEntity.ok(dto);
    }

    /**
     * Create product (generic)
     * POST /api/product
     * Accepts ProductItemDto (optionally containing categoryId inside dto if your DTO supports it)
     */
    @PostMapping("/product")
    public ResponseEntity<ProductItemDto> create(@RequestBody ProductItemDto dto) {
        ProductItemDto created = service.create(dto);
        // return Location header pointing to new resource (if id returned)
        if (created != null && created.getId() != null) {
            return ResponseEntity.created(URI.create("/api/product/" + created.getId())).body(created);
        } else {
            return ResponseEntity.status(201).body(created);
        }
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<ProductItemDto> update(@PathVariable Long id, @RequestBody ProductItemDto dto) {
        ProductItemDto updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ---------------- Listing endpoints (category-scoped & grouped) ----------------

    /**
     * GET /api/categories/{categoryId}/products
     * returns list of simple product DTOs for a category id
     */
    @GetMapping("/categories/{categoryId}/products")
    public ResponseEntity<List<ProductSimpleDTO>> getProductsByCategoryId(@PathVariable Long categoryId) {
        List<ProductSimpleDTO> list = service.getByCategoryId(categoryId);
        return ResponseEntity.ok(list);
    }

    /**
     * GET /api/products
     * optional query param: slug
     * - /api/products?slug=chips  -> list for that slug
     * - /api/products             -> grouped object { all: [...], chips: [...], ... }
     */
    @GetMapping("/products/slug")
    public ResponseEntity<?> getProducts(@RequestParam(required = false) String slug) {
        if (slug == null || slug.isBlank()) {
            Map<String, List<ProductSimpleDTO>> grouped = service.getGroupedProducts();
            return ResponseEntity.ok(grouped);
        } else {
            List<ProductSimpleDTO> list = service.getByCategorySlug(slug);
            return ResponseEntity.ok(list);
        }
    }

    /**
     * Explicit grouped endpoint:
     * GET /api/products/grouped
     */
    @GetMapping("/products/grouped")
    public ResponseEntity<Map<String, List<ProductSimpleDTO>>> getGrouped() {
        return ResponseEntity.ok(service.getGroupedProducts());
    }
}
