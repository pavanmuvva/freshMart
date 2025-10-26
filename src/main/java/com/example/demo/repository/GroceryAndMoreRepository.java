package com.example.demo.repository;


import com.example.demo.entity.GroceryAndMore;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GroceryAndMoreRepository extends JpaRepository<GroceryAndMore, Long> {
    Optional<GroceryAndMore> findByName(String name);
    boolean existsByName(String name);
}
