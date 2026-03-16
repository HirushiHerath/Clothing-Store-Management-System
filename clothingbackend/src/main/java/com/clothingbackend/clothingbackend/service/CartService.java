package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.dto.CartUpdateRequest;
import com.clothingbackend.clothingbackend.model.Cart;
import com.clothingbackend.clothingbackend.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    public Cart addToCart(String userEmail, Long productId, String productName,
                          int quantity, double totalPrice, String size) {
        Cart cartItem = new Cart(userEmail, productId, productName, quantity, totalPrice, size);
        return cartRepository.save(cartItem);
    }

    public List<Cart> getCartItems(String userEmail) {
        return cartRepository.findByUserEmail(userEmail);
    }

    public void updateCartItem(Long cartId, String userEmail, int quantity, String size) {
        Optional<Cart> cartItem = cartRepository.findById(cartId);
        if (!cartItem.isPresent() || !cartItem.get().getUserEmail().equals(userEmail)) {
            throw new RuntimeException("Cart item not found or unauthorized");
        }

        Cart item = cartItem.get();
        item.setQuantity(quantity);
        item.setSize(size);
        cartRepository.save(item);
    }

    public void removeCartItem(Long cartId, String userEmail) {
        Optional<Cart> cartItem = cartRepository.findById(cartId);
        if (!cartItem.isPresent() || !cartItem.get().getUserEmail().equals(userEmail)) {
            throw new RuntimeException("Cart item not found or unauthorized");
        }

        cartRepository.deleteById(cartId);
    }
}