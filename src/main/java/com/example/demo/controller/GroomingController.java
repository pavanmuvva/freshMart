package com.example.demo.controller;

import com.example.demo.entity.GroomingItem;
import com.example.demo.service.GroomingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/grooming")
public class GroomingController {

    private final GroomingService groomingService;

    public GroomingController(GroomingService groomingService) {
        this.groomingService = groomingService;
    }

    // ✅ GET all
    @GetMapping
    public List<GroomingItem> getAll() {
        return groomingService.getAll();
    }

    // ✅ POST
    @PostMapping
    public GroomingItem add(@RequestBody GroomingItem item) {
        return groomingService.add(item);
    }

    // ✅ PUT
    @PutMapping("/{id}")
    public GroomingItem update(@PathVariable Long id, @RequestBody GroomingItem updatedItem) {
        return groomingService.update(id, updatedItem);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        groomingService.delete(id);
        return "Item deleted with id " + id;
    }
}
