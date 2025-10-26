package com.example.demo.controller;

import com.example.demo.dto.UserProductDetailMappingDto;
import com.example.demo.service.UserProductDetailMappingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-product-detail")
@CrossOrigin
public class UserProductDetailMappingController {

    private final UserProductDetailMappingService service;

    public UserProductDetailMappingController(UserProductDetailMappingService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<UserProductDetailMappingDto>> getUserProducts(@PathVariable String userId) {
        return ResponseEntity.ok(service.getUserProducts(userId));
    }

    @PostMapping("/{userId}/{productId}")
    public ResponseEntity<UserProductDetailMappingDto> addProduct(
            @PathVariable String userId,
            @PathVariable String productId,
            @RequestParam int quantity
    ) {
        return ResponseEntity.ok(service.addOrUpdateProduct(userId, productId, quantity));
    }

    @PutMapping("/{userId}/{productId}")
    public ResponseEntity<UserProductDetailMappingDto> updateQuantity(
            @PathVariable String userId,
            @PathVariable String productId,
            @RequestParam int quantity
    ) {
        return ResponseEntity.ok(service.updateQuantity(userId, productId, quantity));
    }

    @DeleteMapping("/{userId}/{productId}")
    public ResponseEntity<Void> removeProduct(
            @PathVariable String userId,
            @PathVariable String productId
    ) {
        service.removeProduct(userId, productId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable String userId) {
        service.clearUserCart(userId);
        return ResponseEntity.noContent().build();
    }
}
