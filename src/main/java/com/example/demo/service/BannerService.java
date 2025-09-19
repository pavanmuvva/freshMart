// src/main/java/com/example/demo/service/BannerService.java
package com.example.demo.service;

import com.example.demo.entity.Banner;
import com.example.demo.repository.BannerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BannerService {
    private final BannerRepository repo;

    public BannerService(BannerRepository repo) {
        this.repo = repo;
    }

    public Banner create(Banner banner) {
        banner.setId(null); // ensure create
        return repo.save(banner);
    }

    public List<Banner> listAll() {
        return repo.findAll();
    }

    public Optional<Banner> findById(Long id) {
        return repo.findById(id);
    }

    public Banner update(Long id, Banner updated) {
        return repo.findById(id).map(existing -> {
            existing.setImage(updated.getImage() != null ? updated.getImage() : existing.getImage());
            existing.setTitle(updated.getTitle() != null ? updated.getTitle() : existing.getTitle());
            existing.setSubtitle(updated.getSubtitle() != null ? updated.getSubtitle() : existing.getSubtitle());
            if (updated.getCta() != null) existing.setCta(updated.getCta());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Banner not found with id " + id));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
