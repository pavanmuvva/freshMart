package com.example.demo.controller;


import com.example.demo.entity.GroceryAndMore;
import com.example.demo.service.GroceryAndMoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/grocery-and-more")
public class GroceryAndMoreController {

    private final GroceryAndMoreService service;

    public GroceryAndMoreController(GroceryAndMoreService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<GroceryAndMore> create(@RequestBody GroceryAndMore item) {
        return ResponseEntity.ok(service.create(item));
    }

    @GetMapping
    public ResponseEntity<List<GroceryAndMore>> list() {
        return ResponseEntity.ok(service.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroceryAndMore> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroceryAndMore> update(@PathVariable Long id, @RequestBody GroceryAndMore item) {
        return ResponseEntity.ok(service.update(id, item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
