package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {
    List<Cart> findByUserEmail(String userEmail);
}