// src/main/java/com/example/demo/repository/TopCategoryRepository.java
package com.example.demo.repository;

import com.example.demo.entity.TopCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TopCategoryRepository extends JpaRepository<TopCategory, Long> {
    Optional<TopCategory> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}
