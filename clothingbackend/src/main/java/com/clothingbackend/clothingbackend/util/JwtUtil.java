package com.clothingbackend.clothingbackend.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

    // Inject secret key from application.properties
    @Value("${jwt.secret.key}")
    private String secret;

    // Static variable for the SECRET_KEY
    public SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // Method to generate token
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000)) // 1 hour expiry
                .signWith(getSecretKey(), SignatureAlgorithm.HS256) // Sign with the dynamic SECRET_KEY
                .compact();
    }

    // Method to parse and validate token
    public Claims parseToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey()) // Use the dynamic SECRET_KEY here
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}