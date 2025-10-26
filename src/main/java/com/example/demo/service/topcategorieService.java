// src/main/java/com/example/demo/service/TopCategoryService.java
package com.example.demo.service;

import com.example.demo.entity.topcategorie;
import com.example.demo.repository.topcategorieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class topcategorieService {
    private final topcategorieRepository repo;

    public topcategorieService(topcategorieRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public topcategorie create(topcategorie category) {
        if (repo.existsByNameIgnoreCase(category.getName())) {
            throw new IllegalArgumentException("TopCategory already exists: " + category.getName());
        }
        category.setId(null);
        return repo.save(category);
    }

    public List<topcategorie> listAll() {
        return repo.findAll();
    }

    public topcategorie findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public topcategorie update(Long id, topcategorie updated) {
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
