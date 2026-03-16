package com.clothingbackend.clothingbackend.dto;

public class ContactRequestDTO {
    private String name;
    private String phoneNumber;
    private String email;
    private String comment;

    // Constructors
    public ContactRequestDTO() {
    }

    public ContactRequestDTO(String name, String phoneNumber, String email, String comment) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.comment = comment;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}