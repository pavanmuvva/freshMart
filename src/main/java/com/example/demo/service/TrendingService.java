package com.example.demo.service;


import com.example.demo.entity.TrendingItem;
import com.example.demo.repository.TrendingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrendingService {

    private final TrendingRepository repo;

    public TrendingService(TrendingRepository repo) {
        this.repo = repo;
    }

    public List<TrendingItem> getAll() {
        return repo.findAll();
    }

    public TrendingItem getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Item not found: " + id));
    }

    public TrendingItem create(TrendingItem item) {
        return repo.save(item);
    }

    public TrendingItem update(Long id, TrendingItem updated) {
        TrendingItem existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Item not found: " + id));
        existing.setName(updated.getName());
        existing.setPrice(updated.getPrice());
        existing.setImage(updated.getImage());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
