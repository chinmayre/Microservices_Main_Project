package com.cybage.CBT.orders.dto;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(
        name = "Order",
        description = "Schema to hold the Order Information"
)
@Data
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "orderId")
public class OrderDto {
    private Long orderId;
    @Schema(
            description = "Products in the order"
    )
    private List<Long> products;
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

    //    public List<ProductDto> getProducts() {
//        return products;
//    }
//
//    public void setProducts(List<ProductDto> products) {
//        this.products = products;
//    }
//
//    public UserProfileDto getUserProfile() {
//        return userProfile;
//    }
//
//    public void setUserProfile(UserProfileDto userProfile) {
//        this.userProfile = userProfile;
//    }
}
