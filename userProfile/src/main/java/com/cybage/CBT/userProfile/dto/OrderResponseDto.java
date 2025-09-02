package com.cybage.CBT.userProfile.dto;

import java.util.List;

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
