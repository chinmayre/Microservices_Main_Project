package com.cybage.demo.CBT.dto;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Schema(
        name = "Product",
        description = "Schema to hold the Product Information"
)
@Data
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "prodId")
public class ProductDto {
    private Long prodId;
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
    private List<OrderDto> orders;

    public Long getProdId() {
        return prodId;
    }

    public void setProdId(Long prodId) {
        this.prodId = prodId;
    }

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

//    public List<OrderDto> getOrders() {
//        return orders;
//    }
//
//    public void setOrders(List<OrderDto> orders) {
//        this.orders = orders;
//    }
}
