package com.cybage.CBT.products.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderResponseDto {

    private Long orderId;

    private List<ProductResponseDto> products;

    private UserProfileResponseDto userProfile;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public List<ProductResponseDto> getProducts() {
        return products;
    }

    public void setProducts(List<ProductResponseDto> products) {
        this.products = products;
    }

    public UserProfileResponseDto getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(UserProfileResponseDto userProfile) {
        this.userProfile = userProfile;
    }
}
