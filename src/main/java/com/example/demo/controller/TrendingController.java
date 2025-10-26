package com.example.demo.controller;


import com.example.demo.entity.TrendingItem;
import com.example.demo.service.TrendingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/trending")
public class TrendingController {

    private final TrendingService service;

    public TrendingController(TrendingService service) {
        this.service = service;
    }

    @GetMapping
    public List<TrendingItem> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrendingItem> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<TrendingItem> create(@RequestBody TrendingItem item) {
        TrendingItem saved = service.create(item);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrendingItem> update(@PathVariable Long id, @RequestBody TrendingItem item) {
        return ResponseEntity.ok(service.update(id, item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Deleted id " + id);
    }
}
