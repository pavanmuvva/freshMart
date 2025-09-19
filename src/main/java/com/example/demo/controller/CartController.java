package com.example.demo.controller;

import com.example.demo.dto.CartItemDto;
import com.example.demo.dto.UpdateCartRequest;
import com.example.demo.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) { this.cartService = cartService; }

    // GET /api/cart  (returns current user's cart)
    @GetMapping
    public ResponseEntity<List<CartItemDto>> getCart(@RequestParam Long id) {
        return ResponseEntity.ok(cartService.getCart(id));
    }

    // POST /api/cart  (add to cart for current user)
    @PostMapping
    public ResponseEntity<CartItemDto> addToCart(
            @RequestBody CartItemDto req
    ) {
        CartItemDto added = cartService.addToCart(req);
        return ResponseEntity.created(URI.create("/api/cart/" + added.getId())).body(added);
    }

    // PUT /api/cart/{cartItemId}  (update quantity)
    @PutMapping("/{cartItemId}")
    public ResponseEntity<CartItemDto> updateCartItem(
            @RequestParam long principal,
            @PathVariable Long cartItemId,
            @Valid @RequestBody UpdateCartRequest req
    ) {
        return ResponseEntity.ok(cartService.updateCartItem(principal, cartItemId, req));
    }

    // DELETE /api/cart/{cartItemId}  (remove item)
    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<Void> removeCartItem(@RequestParam long principal, @PathVariable Long cartItemId) {
        cartService.removeCartItem(principal, cartItemId);
        return ResponseEntity.noContent().build();
    }

    // DELETE /api/cart  (clear user's cart)
    @DeleteMapping
    public ResponseEntity<Void> clearCart(@RequestParam long principal) {
        cartService.clearCart(principal);
        return ResponseEntity.noContent().build();
    }

    // ----------------------------
    // Added endpoints (non-destructive)
    // ----------------------------

    /**
     * Increment cart item quantity by 1.
     * Call example:
     * PATCH /api/cart/items/{cartItemId}/increment?userId=123
     */
    @PutMapping("/items/{cartItemId}/increment")
    public ResponseEntity<CartItemDto> incrementCartItem(
            @RequestParam("userId") long userId,
            @PathVariable Long cartItemId
    ) {
        CartItemDto updated = cartService.incrementCartItem(userId, cartItemId);
        return ResponseEntity.ok(updated);
    }

    /**
     * Change cart item quantity by an arbitrary delta (positive or negative).
     * Request body: { "delta": 1 }
     * Call example:
     * PATCH /api/cart/items/{cartItemId}/delta?userId=123
     */
    @PutMapping("/items/{cartItemId}/delta")
    public ResponseEntity<CartItemDto> changeCartItemQuantityByDelta(
            @RequestParam("userId") long userId,
            @PathVariable Long cartItemId,
            @RequestBody Map<String, Integer> body
    ) {
        int delta = body.getOrDefault("delta", 0);
        CartItemDto updated = cartService.changeQuantityByDelta(userId, cartItemId, delta);
        return ResponseEntity.ok(updated);
    }

    // ----------------------------
    // NEW: API to get total items in cart
    // ----------------------------
    @GetMapping("/items/count")
    public ResponseEntity<Integer> getTotalItemCount(@RequestParam("userId") long userId) {
        int total = cartService.getTotalItemCount(userId);
        return ResponseEntity.ok(total);
    }
}
