package com.clothingbackend.clothingbackend.repository;

import com.clothingbackend.clothingbackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByEmail(String email);
}