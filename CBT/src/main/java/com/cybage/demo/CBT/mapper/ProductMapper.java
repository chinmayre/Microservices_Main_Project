package com.cybage.demo.CBT.mapper;

import com.cybage.demo.CBT.dto.ProductDto;
import com.cybage.demo.CBT.entities.ProductModel;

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
