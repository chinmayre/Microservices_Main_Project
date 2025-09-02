package com.cybage.CBT.products.mapper;


import com.cybage.CBT.products.dto.ProductDto;
import com.cybage.CBT.products.entities.ProductModel;

public class ProductMapper {
    public static ProductDto mapToProductDto(ProductModel product, ProductDto productDto) {
        productDto.setProdTitle(product.getProdTitle());
        productDto.setProdDescription(product.getProdDescription());
        productDto.setProdPrice(product.getProdPrice());
        return productDto;
    }

    public static ProductModel mapTOProduct(ProductDto productDto, ProductModel product) {
        product.setProdTitle(productDto.getProdTitle());
        product.setProdDescription(productDto.getProdDescription());
        product.setProdPrice(product.getProdPrice());
        return product;
    }
}
