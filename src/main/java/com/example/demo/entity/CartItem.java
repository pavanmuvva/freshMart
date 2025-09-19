package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cart_items", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "product_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // username of logged-in user
    @Column( nullable = false)
    private long userId;

    // product reference id
    @Column(name = "product_id", nullable = false)
    private Long productId;

    // snapshot fields (safe for later changes)
    @Column(name = "product_title")
    private String productTitle;

    @Column(name = "product_image_url")
    private String productImageUrl;

    @Column(name = "unit_price", nullable = false)
    private Double unitPrice = 0.0;

    @Column(nullable = false)
    private Integer quantity = 1;

    @Column(name = "total_price", nullable = false)
    private Double totalPrice = 0.0;

    @Column(name = "is_active")
    private Boolean active = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
        recalc();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
        recalc();
    }

    public void recalc() {
        if (unitPrice == null) unitPrice = 0.0;
        if (quantity == null) quantity = 1;
        this.totalPrice = unitPrice * quantity;
    }
}
