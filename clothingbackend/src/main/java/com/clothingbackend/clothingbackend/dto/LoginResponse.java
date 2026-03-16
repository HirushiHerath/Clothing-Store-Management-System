package com.clothingbackend.clothingbackend.dto;

public class LoginResponse {

    private String token;
    private String message;
    private String email;
    private String fullName;

    // Constructor
    public LoginResponse(String token, String message, String email, String fullName) {
        this.token = token;
        this.message = message;
        this.email = email;
        this.fullName = fullName;
    }

    // Getters and setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}