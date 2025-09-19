package com.example.demo.repository;

import com.example.demo.entity.UserProductDetailMapping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProductMappingRepository extends JpaRepository<UserProductDetailMapping, Long> {
}
