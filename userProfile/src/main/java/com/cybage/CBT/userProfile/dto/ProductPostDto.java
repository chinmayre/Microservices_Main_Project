package com.cybage.CBT.userProfile.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(
        name = "Product Post",
        description = "Schema to hold the Product Information when using POST/PUT"
)
@Data
public class ProductPostDto {
    @Schema(
            description = "Name of the Product", example = "Adidas Shoes"
    )
    @NotEmpty(message = "Product Name cannot be null or empty")
    private String prodTitle;
    @Schema(
            description = "Description of the Product", example = "Impossible is Nothing"
    )
    @NotEmpty(message = "Product Description cannot be null or empty")
    @Size(min = 5, message = "Product Description should be more than 5 characters")
    private String prodDescription;
    @Schema(
            description = "Price of the Product", example = "4000.0"
    )
    private double prodPrice;

    public String getProdTitle() {
        return prodTitle;
    }

    public void setProdTitle(String prodTitle) {
        this.prodTitle = prodTitle;
    }

    public String getProdDescription() {
        return prodDescription;
    }

    public void setProdDescription(String prodDescription) {
        this.prodDescription = prodDescription;
    }

    public double getProdPrice() {
        return prodPrice;
    }

    public void setProdPrice(double prodPrice) {
        this.prodPrice = prodPrice;
    }
}
