package com.example.demo.repository;

import com.example.demo.entity.SnackAndDrink;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SnackAndDrinkRepository extends JpaRepository<SnackAndDrink, Long> {
    Optional<SnackAndDrink> findByName(String name);
    boolean existsByName(String name);
}
