package com.example.demo.repository;

import com.example.demo.entity.CategoryGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryGroupRepository extends JpaRepository<CategoryGroup, Long> {
    List<CategoryGroup> findByActiveTrue();
    CategoryGroup findBySlug(String slug);
}
