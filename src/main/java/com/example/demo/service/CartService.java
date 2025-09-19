package com.example.demo.service;

import com.example.demo.dto.CartItemDto;
import com.example.demo.dto.UpdateCartRequest;
import com.example.demo.entity.CartItem;
import com.example.demo.entity.OfferProductItem;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.repository.CartItemRepository;
import com.example.demo.repository.OfferProductItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartService {

    private final CartItemRepository cartRepo;
    private final OfferProductItemRepository productRepo;

    public CartService(CartItemRepository cartRepo, OfferProductItemRepository productRepo) {
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
    }

    private CartItemDto toDto(CartItem c) {
        return new CartItemDto(
                c.getId(),
                c.getUserId(),
                c.getProductId(),
                c.getProductTitle(),
                c.getProductImageUrl(),
                c.getUnitPrice(),
                c.getQuantity(),
                c.getTotalPrice(),
                c.getActive()
        );
    }

    private void requireAuthenticated(String username) {
        if (username == null || username.isBlank()) {
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.UNAUTHORIZED, "User not authenticated");
        }
    }

    /**
     * Add product to user's cart. If exists, increment quantity.
     */
    @Transactional
    public CartItemDto addToCart(CartItemDto req) {
        OfferProductItem product = productRepo.findById(req.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + req.getProductId()));

        CartItem existing = cartRepo.findByUserIdAndProductIdAndActiveTrue(req.getUserId(), req.getProductId())
                .orElse(null);

        if (existing != null) {
            int newQty = existing.getQuantity() + (req.getQuantity() == null ? 1 : req.getQuantity());
            existing.setQuantity(newQty);
            existing.setUnitPrice(product.getPrice() == null ? 0.0 : product.getPrice());
            existing.recalc();
            CartItem saved = cartRepo.save(existing);
            return toDto(saved);
        } else {
            CartItem ci = CartItem.builder()
                    .userId(req.getUserId())
                    .productId(product.getId())
                    .productTitle(product.getTitle())
                    .productImageUrl(product.getImageUrl())
                    .unitPrice(product.getPrice() == null ? 0.0 : product.getPrice())
                    .quantity(req.getQuantity() == null ? 1 : req.getQuantity())
                    .active(true)
                    .build();
            ci.recalc();
            CartItem saved = cartRepo.save(ci);
            return toDto(saved);
        }
    }

    public List<CartItemDto> getCart(long id) {
        return cartRepo.findByUserIdAndActiveTrueOrderByCreatedAtAsc(id)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public CartItemDto updateCartItem(Long id, Long cartItemId, UpdateCartRequest req) {
        CartItem ci = cartRepo.findByIdAndUserId(cartItemId, id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found: " + cartItemId));
        if (req.getQuantity() != null) {
            ci.setQuantity(req.getQuantity());
        }
        OfferProductItem product = productRepo.findById(ci.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + ci.getProductId()));
        ci.setUnitPrice(product.getPrice() == null ? 0.0 : product.getPrice());

        ci.recalc();
        CartItem saved = cartRepo.save(ci);
        return toDto(saved);
    }

    @Transactional
    public void removeCartItem(long id, Long cartItemId) {
        CartItem ci = cartRepo.findByIdAndUserId(cartItemId, id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found: " + cartItemId));
        cartRepo.delete(ci);
    }

    @Transactional
    public void clearCart(Long id) {
        List<CartItem> list = cartRepo.findByUserIdAndActiveTrueOrderByCreatedAtAsc(id);
        cartRepo.deleteAll(list);
    }

    // ----------------------------
    // Added service helpers (non-destructive)
    // ----------------------------

    @Transactional
    public CartItemDto incrementCartItem(Long userId, Long cartItemId) {
        CartItem ci = cartRepo.findByIdAndUserId(cartItemId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found: " + cartItemId));

        int newQty = (ci.getQuantity() == null ? 0 : ci.getQuantity()) + 1;
        ci.setQuantity(newQty);

        OfferProductItem product = productRepo.findById(ci.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + ci.getProductId()));
        ci.setUnitPrice(product.getPrice() == null ? 0.0 : product.getPrice());

        ci.recalc();
        CartItem saved = cartRepo.save(ci);
        return toDto(saved);
    }

    @Transactional
    public CartItemDto changeQuantityByDelta(Long userId, Long cartItemId, int delta) {
        CartItem ci = cartRepo.findByIdAndUserId(cartItemId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found: " + cartItemId));

        int current = (ci.getQuantity() == null ? 0 : ci.getQuantity());
        int newQty = current + delta;
        if (newQty < 0) newQty = 0;

        ci.setQuantity(newQty);

        OfferProductItem product = productRepo.findById(ci.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + ci.getProductId()));
        ci.setUnitPrice(product.getPrice() == null ? 0.0 : product.getPrice());

        ci.recalc();
        CartItem saved = cartRepo.save(ci);
        return toDto(saved);
    }

    // ----------------------------
    // NEW: Service to get total items in cart
    // ----------------------------
    public int getTotalItemCount(Long userId) {
        List<CartItem> cartItems = cartRepo.findByUserIdAndActiveTrueOrderByCreatedAtAsc(userId);
        return cartItems.stream()
                .mapToInt(ci -> ci.getQuantity() == null ? 0 : ci.getQuantity())
                .sum();
    }
}
