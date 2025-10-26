package com.example.demo.repository;


import com.example.demo.entity.GroomingItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroomingRepository extends JpaRepository<GroomingItem, Long> {
}
