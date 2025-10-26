package com.example.demo.repository;

import com.example.demo.entity.UserProductDetailMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserProductDetailMappingRepository extends JpaRepository<UserProductDetailMapping, Long> {
    List<UserProductDetailMapping> findByUserid(String userId);
    List<UserProductDetailMapping> findByUseridAndProductid(String userId, String productId);
}
