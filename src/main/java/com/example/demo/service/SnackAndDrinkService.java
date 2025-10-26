package com.example.demo.service;

import com.example.demo.entity.SnackAndDrink;
import com.example.demo.repository.SnackAndDrinkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SnackAndDrinkService {

    private final SnackAndDrinkRepository repo;

    public SnackAndDrinkService(SnackAndDrinkRepository repo) {
        this.repo = repo;
    }

    public SnackAndDrink create(SnackAndDrink dto) {
        // ensure create doesn't try to merge an existing id
        dto.setId(null);
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
        if (repo.existsByName(dto.getName())) {
            throw new IllegalStateException("Item already exists with name: " + dto.getName());
        }
        return repo.save(dto);
    }

    public List<SnackAndDrink> listAll() {
        return repo.findAll();
    }

    public SnackAndDrink getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public SnackAndDrink update(Long id, SnackAndDrink dto) {
        SnackAndDrink existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        existing.setName(dto.getName());
        existing.setImage(dto.getImage());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
