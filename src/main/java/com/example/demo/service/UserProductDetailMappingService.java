package com.example.demo.service;

import com.example.demo.dto.UserProductDetailMappingDto;
import com.example.demo.entity.ProductItem;
import com.example.demo.entity.UserProductDetailMapping;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.repository.ProductItemRepository;
import com.example.demo.repository.UserProductDetailMappingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserProductDetailMappingService {

    private final UserProductDetailMappingRepository repo;
    private final ProductItemRepository productRepo;

    public UserProductDetailMappingService(UserProductDetailMappingRepository repo, ProductItemRepository productRepo) {
        this.repo = repo;
        this.productRepo = productRepo;
    }

    private UserProductDetailMappingDto toDto(UserProductDetailMapping mapping) {
        ProductItem product = productRepo.findById(Long.parseLong(mapping.getProductid()))
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + mapping.getProductid()));
        int quantity = Integer.parseInt(mapping.getQuantity());
        boolean outOfStock = product.getQuantity() < quantity;
        return UserProductDetailMappingDto.builder()
                .id(mapping.getId())
                .userId(mapping.getUserid())
                .productId(mapping.getProductid())
                .quantity(quantity)
                .outOfStock(outOfStock)
                .build();
    }

    public List<UserProductDetailMappingDto> getUserProducts(String userId) {
        return repo.findByUserid(userId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional
    public UserProductDetailMappingDto addOrUpdateProduct(String userId, String productId, int quantity) {
        ProductItem product = productRepo.findById(Long.parseLong(productId))
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        List<UserProductDetailMapping> existing = repo.findByUseridAndProductid(userId, productId);
        UserProductDetailMapping mapping;

        if (!existing.isEmpty()) {
            mapping = existing.get(0);
            int newQuantity = Integer.parseInt(mapping.getQuantity()) + quantity;
            mapping.setQuantity(String.valueOf(newQuantity));
        } else {
            mapping = UserProductDetailMapping.builder()
                    .id(System.currentTimeMillis())  // simple id generation
                    .userid(userId)
                    .productid(productId)
                    .quantity(String.valueOf(quantity))
                    .build();
        }

        UserProductDetailMapping saved = repo.save(mapping);
        return toDto(saved);
    }

    @Transactional
    public void removeProduct(String userId, String productId) {
        List<UserProductDetailMapping> existing = repo.findByUseridAndProductid(userId, productId);
        existing.forEach(repo::delete);
    }

    @Transactional
    public UserProductDetailMappingDto updateQuantity(String userId, String productId, int quantity) {
        List<UserProductDetailMapping> existing = repo.findByUseridAndProductid(userId, productId);
        if (existing.isEmpty()) throw new ResourceNotFoundException("Mapping not found");
        UserProductDetailMapping mapping = existing.get(0);
        mapping.setQuantity(String.valueOf(quantity));
        UserProductDetailMapping saved = repo.save(mapping);
        return toDto(saved);
    }

    @Transactional
    public void clearUserCart(String userId) {
        List<UserProductDetailMapping> list = repo.findByUserid(userId);
        repo.deleteAll(list);
    }
}
