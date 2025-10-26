package com.example.demo.service;


import com.example.demo.entity.GroceryAndMore;
import com.example.demo.repository.GroceryAndMoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GroceryAndMoreService {

    private final GroceryAndMoreRepository repo;

    public GroceryAndMoreService(GroceryAndMoreRepository repo) {
        this.repo = repo;
    }

    public GroceryAndMore create(GroceryAndMore item) {
        if (repo.existsByName(item.getName())) {
            throw new IllegalStateException("Item already exists with name: " + item.getName());
        }
        return repo.save(item);
    }

    public List<GroceryAndMore> listAll() {
        return repo.findAll();
    }

    public GroceryAndMore getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public GroceryAndMore update(Long id, GroceryAndMore updated) {
        GroceryAndMore existing = getById(id);
        existing.setName(updated.getName());
        existing.setImage(updated.getImage());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
