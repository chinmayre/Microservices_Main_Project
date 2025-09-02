package com.cybage.CBT.products.services;

import com.cybage.CBT.products.dto.ProductDto;
import com.cybage.CBT.products.dto.ProductPostDto;
import com.cybage.CBT.products.dto.ProductResponseDto;

import java.util.List;

public interface IProductService {
    public ProductDto createProduct(ProductPostDto productDto);

    public List<ProductResponseDto> getAllProducts();

    public ProductResponseDto getSingleProduct(Long prodId);

    public ProductResponseDto getSingleProductMicroService(Long prodId);

    public ProductResponseDto updateSingleProduct(ProductPostDto productDto, Long prodId);

    public void deleteSingleProduct(Long prodId);
}
