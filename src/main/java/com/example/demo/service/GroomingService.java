package com.example.demo.service;


import com.example.demo.entity.GroomingItem;
import com.example.demo.repository.GroomingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroomingService {

    private final GroomingRepository groomingRepository;

    public GroomingService(GroomingRepository groomingRepository) {
        this.groomingRepository = groomingRepository;
    }

    public List<GroomingItem> getAll() {
        return groomingRepository.findAll();
    }

    public GroomingItem add(GroomingItem item) {
        return groomingRepository.save(item);
    }

    public GroomingItem update(Long id, GroomingItem updatedItem) {
        GroomingItem existing = groomingRepository.findById(id).orElseThrow();
        existing.setName(updatedItem.getName());
        existing.setImage(updatedItem.getImage());
        return groomingRepository.save(existing);
    }

    public void delete(Long id) {
        groomingRepository.deleteById(id);
    }
}
