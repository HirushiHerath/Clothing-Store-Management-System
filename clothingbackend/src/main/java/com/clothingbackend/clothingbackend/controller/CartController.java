package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.dto.CartRequest;
import com.clothingbackend.clothingbackend.dto.CartUpdateRequest;
import com.clothingbackend.clothingbackend.model.Cart;
import com.clothingbackend.clothingbackend.service.CartService;
import com.clothingbackend.clothingbackend.util.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@RequestBody CartRequest cartRequest,
                                            @RequestHeader("Authorization") String token) {
        try {
            token = token.replace("Bearer ", "");
            Jws<Claims> claims = Jwts.parserBuilder()
                    .setSigningKey(jwtUtil.getSecretKey())
                    .build()
                    .parseClaimsJws(token);

            String userEmail = claims.getBody().getSubject();

            cartService.addToCart(
                    userEmail,
                    cartRequest.getProductId(),
                    cartRequest.getProductName(),
                    cartRequest.getQuantity(),
                    cartRequest.getTotalPrice(),
                    cartRequest.getSize()
            );

            return ResponseEntity.ok("Item added to cart successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(401).body("Invalid Token!");
        }
    }

    @GetMapping("/list")
    public ResponseEntity<?> getCartItems(@RequestHeader("Authorization") String token) {
        try {
            token = token.replace("Bearer ", "");
            Jws<Claims> claims = Jwts.parserBuilder()
                    .setSigningKey(jwtUtil.getSecretKey())
                    .build()
                    .parseClaimsJws(token);

            String userEmail = claims.getBody().getSubject();
            return ResponseEntity.ok(cartService.getCartItems(userEmail));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(401).body("Invalid Token!");
        }
    }

    @PutMapping("/update/{cartId}")
    public ResponseEntity<String> updateCartItem(
            @PathVariable Long cartId,
            @RequestBody CartUpdateRequest updateRequest,
            @RequestHeader("Authorization") String token) {
        try {
            token = token.replace("Bearer ", "");
            Jws<Claims> claims = Jwts.parserBuilder()
                    .setSigningKey(jwtUtil.getSecretKey())
                    .build()
                    .parseClaimsJws(token);

            String userEmail = claims.getBody().getSubject();

            // Delegate to service layer
            cartService.updateCartItem(cartId, userEmail,
                    updateRequest.getQuantity(), updateRequest.getSize());

            return ResponseEntity.ok("Cart item updated successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(401).body("Invalid Token!");
        }
    }

    @DeleteMapping("/remove/{cartId}")
    public ResponseEntity<String> removeCartItem(
            @PathVariable Long cartId,
            @RequestHeader("Authorization") String token) {
        try {
            token = token.replace("Bearer ", "");
            Jws<Claims> claims = Jwts.parserBuilder()
                    .setSigningKey(jwtUtil.getSecretKey())
                    .build()
                    .parseClaimsJws(token);

            String userEmail = claims.getBody().getSubject();

            // Delegate to service layer
            cartService.removeCartItem(cartId, userEmail);

            return ResponseEntity.ok("Item removed from cart");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(401).body("Invalid Token!");
        }
    }
}