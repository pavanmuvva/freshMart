package com.example.demo.repository;


import com.example.demo.entity.TrendingItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrendingRepository extends JpaRepository<TrendingItem, Long> {
}
