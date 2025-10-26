package com.example.demo.repository;

import com.example.demo.entity.HouseholdItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface HouseholdItemRepository extends JpaRepository<HouseholdItem, Long> {
    boolean existsByName(String name);
    List<HouseholdItem> findAllByNameIn(Set<String> names);
}
