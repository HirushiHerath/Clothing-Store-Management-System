package com.clothingbackend.clothingbackend.dto;

public class CartRequest {
    private Long productId;
    private int quantity;
    private String productName;
    private double totalPrice;
    private String size;
    private String imageUrl;  // Added image URL field

    // Getters and Setters
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getImageUrl() {
        return imageUrl;  // Getter for image URL
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;  // Setter for image URL
    }
}
