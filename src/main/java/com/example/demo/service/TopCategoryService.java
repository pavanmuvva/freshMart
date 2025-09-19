// src/main/java/com/example/demo/service/TopCategoryService.java
package com.example.demo.service;

import com.example.demo.entity.TopCategory;
import com.example.demo.repository.TopCategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TopCategoryService {
    private final TopCategoryRepository repo;

    public TopCategoryService(TopCategoryRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public TopCategory create(TopCategory category) {
        if (repo.existsByNameIgnoreCase(category.getName())) {
            throw new IllegalArgumentException("TopCategory already exists: " + category.getName());
        }
        category.setId(null);
        return repo.save(category);
    }

    public List<TopCategory> listAll() {
        return repo.findAll();
    }

    public TopCategory findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public TopCategory update(Long id, TopCategory updated) {
        return repo.findById(id).map(existing -> {
            existing.setName(updated.getName() != null ? updated.getName() : existing.getName());
            existing.setImage(updated.getImage() != null ? updated.getImage() : existing.getImage());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("TopCategory not found: " + id));
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
