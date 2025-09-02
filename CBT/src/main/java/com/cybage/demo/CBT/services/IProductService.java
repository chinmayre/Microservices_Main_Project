package com.cybage.demo.CBT.services;

import com.cybage.demo.CBT.dto.ProductDto;
import com.cybage.demo.CBT.dto.ProductPostDto;

import java.util.List;

public interface IProductService {
    public ProductDto createProduct(ProductPostDto productDto);

    public List<ProductDto> getAllProducts();

    public ProductDto getSingleProduct(Long prodId);

    public ProductDto updateSingleProduct(ProductPostDto productDto, Long prodId);

    public void deleteSingleProduct(Long prodId);
}
