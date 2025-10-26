package com.example.demo.service;

import com.example.demo.dto.BatchCreateResult;
import com.example.demo.entity.HouseholdItem;
import com.example.demo.repository.HouseholdItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class HouseholdService {

    private final HouseholdItemRepository repo;

    public HouseholdService(HouseholdItemRepository repo) {
        this.repo = repo;
    }

    public HouseholdItem create(HouseholdItem dto) {
        dto.setId(null); // avoid merge of detached object
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("name is required");
        }
        if (repo.existsByName(dto.getName())) {
            throw new IllegalStateException("Item already exists with name: " + dto.getName());
        }
        return repo.save(dto);
    }

    public List<HouseholdItem> listAll() {
        return repo.findAll();
    }

    public HouseholdItem getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public HouseholdItem update(Long id, HouseholdItem dto) {
        HouseholdItem existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        existing.setName(dto.getName());
        existing.setImage(dto.getImage());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    // Batch create: returns created items and skipped names (duplicates/invalid)
    public BatchCreateResult createAll(List<HouseholdItem> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return new BatchCreateResult(Collections.emptyList(), Collections.emptyList());
        }

        List<HouseholdItem> valid = dtos.stream()
            .filter(Objects::nonNull)
            .filter(d -> d.getName() != null && !d.getName().trim().isEmpty())
            .map(d -> { d.setId(null); d.setName(d.getName().trim()); return d; })
            .collect(Collectors.toList());

        Set<String> names = valid.stream().map(HouseholdItem::getName).collect(Collectors.toSet());
        List<String> already = repo.findAllByNameIn(names).stream()
            .map(HouseholdItem::getName).collect(Collectors.toList());

        List<HouseholdItem> toSave = valid.stream()
            .filter(d -> !already.contains(d.getName()))
            .collect(Collectors.toList());

        List<HouseholdItem> saved = toSave.isEmpty() ? Collections.emptyList() : repo.saveAll(toSave);

        // collect invalids
        List<String> invalid = dtos.stream()
            .filter(Objects::nonNull)
            .filter(d -> d.getName() == null || d.getName().trim().isEmpty())
            .map(d -> d == null ? "null" : (d.getName()==null ? "null-name" : d.getName()))
            .collect(Collectors.toList());

        List<String> skipped = new ArrayList<>();
        skipped.addAll(already);
        skipped.addAll(invalid);

        return new BatchCreateResult(saved, skipped);
    }
}
