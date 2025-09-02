package com.cybage.CBT.userProfile.dto;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(
        name = "Order POST",
        description = "Schema to hold the Order using POST/PUT"
)
@Data
public class OrderPostDto {
    @Schema(
            description = "Products in the order"
    )
    private List<ProductDto> products;
    private UserProfileDto userProfile;

    public List<ProductDto> getProducts() {
        return products;
    }

    public void setProducts(List<ProductDto> products) {
        this.products = products;
    }

    public UserProfileDto getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(UserProfileDto userProfile) {
        this.userProfile = userProfile;
    }
}
