package com.clothingbackend.clothingbackend.service;

import com.clothingbackend.clothingbackend.model.User;
import com.clothingbackend.clothingbackend.repository.UserRepository;
import com.clothingbackend.clothingbackend.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;

import java.util.Date;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil; // Inject JwtUtil

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public User registerUser(User user) {
        System.out.println("Registering user: " + user.getEmail());
        return userRepository.save(user);
    }

    public Optional<User> authenticateUser(String email, String password) {
        Optional<User> user = userRepository.findById(email);

        if (user.isPresent()) {
            System.out.println("User found: " + user.get().getEmail());
            System.out.println("Stored password: " + user.get().getPassword());
            System.out.println("Entered password: " + password);

            if (user.get().getPassword().equals(password)) {
                System.out.println("Password match.");
                return user;
            } else {
                System.out.println("Password mismatch.");
            }
        } else {
            System.out.println("User not found with email: " + email);
        }

        return Optional.empty();
    }

    public String generateJwtToken(User user) {
        // Use the generateToken method from JwtUtil
        return jwtUtil.generateToken(user.getEmail());
    }

    // Add this method to UserService
    public void invalidateToken(String token) {
        // Option 1: Store invalidated tokens in a database (recommended)
        // tokenBlacklistRepository.save(new InvalidToken(token));

        // Option 2: Short-term solution (for testing) - just log it
        System.out.println("Token invalidated: " + token);
    }
}