package com.cybage.CBT.products.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
public class OrdersModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long orderId;

//    @ManyToMany
//    @JoinTable(name = "product_order", joinColumns = @JoinColumn(name = "order_id"), inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<Long> products;

//    @ManyToOne
//    @JoinColumn(name = "user_profile")
    private Long userProfile;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public List<Long> getProducts() {
        return products;
    }

    public void setProducts(List<Long> products) {
        this.products = products;
    }

    public Long getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(Long userProfile) {
        this.userProfile = userProfile;
    }

    //    public List<ProductModel> getProducts() {
//        return products;
//    }
//
//    public void setProducts(List<ProductModel> products) {
//        this.products = products;
//    }
//
//    public UserProfileModel getUserProfile() {
//        return userProfile;
//    }
//
//    public void setUserProfile(UserProfileModel userProfile) {
//        this.userProfile = userProfile;
//    }
}
