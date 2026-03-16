package com.clothingbackend.clothingbackend.controller;

import com.clothingbackend.clothingbackend.dto.LoginResponse;
import com.clothingbackend.clothingbackend.model.User;
import com.clothingbackend.clothingbackend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        if (userService.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().body("Email already in use");
        }

        userService.registerUser(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody User user) {
        Optional<User> authenticatedUser = userService.authenticateUser(user.getEmail(), user.getPassword());

        if (authenticatedUser.isPresent()) {
            String token = userService.generateJwtToken(authenticatedUser.get());

            LoginResponse response = new LoginResponse(
                    token,
                    "Login successful",
                    authenticatedUser.get().getEmail(),
                    authenticatedUser.get().getFullName()
            );

            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid credentials"));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logoutUser(@RequestHeader("Authorization") String token) {
        if (token != null && token.startsWith("Bearer ")) {
            String jwtToken = token.substring(7); // Remove "Bearer " prefix
            userService.invalidateToken(jwtToken); // Invalidate the token
        }
        return ResponseEntity.ok("Logged out successfully");
    }
}