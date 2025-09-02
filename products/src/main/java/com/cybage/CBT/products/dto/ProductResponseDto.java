package com.cybage.CBT.products.dto;

import com.cybage.CBT.products.entities.OrdersModel;
import jakarta.persistence.CascadeType;
import jakarta.persistence.ManyToMany;
import lombok.Data;

import java.util.List;

@Data
public class ProductResponseDto {

    private Long prodId;
    private String prodTitle;
    private String prodDescription;
    private double prodPrice;

    List<OrderResponseDto> orders;

    public ProductResponseDto(Long prodId, String prodTitle, String prodDescription, double prodPrice, List<OrderResponseDto> orders) {
        this.prodId = prodId;
        this.prodTitle = prodTitle;
        this.prodDescription = prodDescription;
        this.prodPrice = prodPrice;
        this.orders = orders;
    }

    public ProductResponseDto() {
    }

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

    public List<OrderResponseDto> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderResponseDto> orders) {
        this.orders = orders;
    }
}
