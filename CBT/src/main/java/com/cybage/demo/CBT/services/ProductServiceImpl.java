package com.cybage.demo.CBT.services;

import com.cybage.demo.CBT.dto.ProductDto;
import com.cybage.demo.CBT.dto.ProductPostDto;
import com.cybage.demo.CBT.entities.ProductModel;
import com.cybage.demo.CBT.exceptions.CustomDatabaseException;
import com.cybage.demo.CBT.exceptions.ProductNotFoundException;
import com.cybage.demo.CBT.repositories.ProductRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements IProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ProductDto createProduct(ProductPostDto productDto) {
        log.info("Creating product with title: {}", productDto.getProdTitle());
        try {
            ProductModel createdProduct = productRepository.save(modelMapper.map(productDto, ProductModel.class));
            log.info("Successfully created product with ID: {}", createdProduct.getProdId());
            return modelMapper.map(createdProduct, ProductDto.class);
        } catch (Exception e) {
            log.error("Failed to save product: {}", e.getMessage(), e);
            throw new CustomDatabaseException("Failed To Save Entity!! " + e.getMessage(), e);
        }
    }

    @Override
    public List<ProductDto> getAllProducts() {
        log.info("Fetching all products");
        try {
            List<ProductModel> listOfProducts = productRepository.findAll();
            log.info("Successfully fetched {} products", listOfProducts.size());
            return listOfProducts.stream()
                    .map(prod -> modelMapper.map(prod, ProductDto.class))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error occurred while fetching products: {}", e.getMessage(), e);
            throw new RuntimeException("Error occurred while fetching products", e);
        }
    }

    @Override
    public ProductDto getSingleProduct(Long prodId) {
        log.info("Fetching product with ID: {}", prodId);
        try {
            Optional<ProductModel> product = productRepository.findById(prodId);
            if (product.isPresent()) {
                log.info("Successfully fetched product with ID: {}", prodId);
                return modelMapper.map(product, ProductDto.class);
            } else {
                log.warn("No product found with ID: {}", prodId);
                throw new ProductNotFoundException("Failed to Fetch Such a Product with this Id!! " + prodId);
            }
        } catch (ProductNotFoundException exp) {
            throw exp;
        } catch (Exception e) {
            log.error("Error occurred while fetching product: {}", e.getMessage(), e);
            throw new RuntimeException("Error occurred while fetching products", e);
        }
    }

    @Override
    public ProductDto updateSingleProduct(ProductPostDto productDto, Long prodId) {
        log.info("Updating product with ID: {}", prodId);
        try {
            Optional<ProductModel> product = productRepository.findById(prodId);
            if (product.isPresent()) {
                ProductModel productModel = product.get();
                productModel.setProdTitle(productDto.getProdTitle());
                productModel.setProdDescription(productDto.getProdDescription());
                productModel.setProdPrice(productDto.getProdPrice());

                try {
                    ProductModel updatedProduct = productRepository.save(productModel);
                    log.info("Successfully updated product with ID: {}", updatedProduct.getProdId());
                    return modelMapper.map(updatedProduct, ProductDto.class);
                } catch (Exception e) {
                    log.error("Failed to save updated product: {}", e.getMessage(), e);
                    throw new CustomDatabaseException("Failed To Save the Updated Entity: " + e.getMessage(), e);
                }
            } else {
                log.warn("No product found with ID: {}", prodId);
                throw new ProductNotFoundException("Failed to Fetch Such a Product with given Id!!! " + prodId);
            }
        } catch (CustomDatabaseException | ProductNotFoundException exp) {
            throw exp;
        } catch (Exception e) {
            log.error("Error occurred while updating product: {}", e.getMessage(), e);
            throw new RuntimeException("Error occurred while updating products", e);
        }
    }

    @Override
    public void deleteSingleProduct(Long prodId) {
        log.info("Deleting product with ID: {}", prodId);
        try {
            if (!productRepository.existsById(prodId)) {
                log.warn("No product found with ID: {}", prodId);
                throw new ProductNotFoundException("Failed to Fetch Such a Product with this Id!!! " + prodId);
            }
            productRepository.deleteById(prodId);
            log.info("Successfully deleted product with ID: {}", prodId);
        } catch (ProductNotFoundException exp) {
            throw exp;
        } catch (Exception e) {
            log.error("Error occurred while deleting product: {}", e.getMessage(), e);
            throw new RuntimeException("Error occurred while deleting products", e);
        }
    }
}