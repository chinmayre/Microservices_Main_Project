package com.cybage.CBT.products.services;

import com.cybage.CBT.products.dto.*;
import com.cybage.CBT.products.entities.OrdersModel;
import com.cybage.CBT.products.entities.ProductModel;
import com.cybage.CBT.products.entities.UserProfileModel;
import com.cybage.CBT.products.exceptions.CustomDatabaseException;
import com.cybage.CBT.products.exceptions.ProductNotFoundException;
import com.cybage.CBT.products.external.services.OrderServiceExternal;
import com.cybage.CBT.products.external.services.UserProfileServiceExternal;
import com.cybage.CBT.products.repositories.ProductRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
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

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private OrderServiceExternal orderServiceExternal;

    @Autowired
    private UserProfileServiceExternal userProfileServiceExternal;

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
    public List<ProductResponseDto> getAllProducts() {
        log.info("Fetching all products");
        try {
            List<ProductModel> listOfProducts = productRepository.findAll();
            log.info("Successfully fetched {} products", listOfProducts.size());
            List<ProductResponseDto> productResponseDtoList = listOfProducts.stream()
                    .map(prod -> modelMapper.map(prod, ProductResponseDto.class))
                    .toList();
            List<ProductResponseDto> returnListOfProductResponseDto = new ArrayList<>();
            for (ProductResponseDto responseDto : productResponseDtoList) {
                List<OrdersModel> ordersModelList = orderServiceExternal.getOrdersByProdId(responseDto.getProdId());
                List<OrderResponseDto> orderResponseDtos = new ArrayList<>();
                for (OrdersModel ordersModel : ordersModelList) {
                    List<Long> productIdsList = ordersModel.getProducts();
                    OrderResponseDto orderResponseDto = new OrderResponseDto();
                    ResponseEntity<ResponseDto> userProfileResponseDto = userProfileServiceExternal.getSingleUserProfile(ordersModel.getUserProfile());
                    List<ProductResponseDto> newProductResponseDtoList = new ArrayList<>();
                    for (Long aLong : productIdsList) {
                        Optional<ProductModel> productResponseDto = productRepository.findById(aLong);
                        if (productResponseDto.isPresent()) {
                            newProductResponseDtoList.add(modelMapper.map(productResponseDto, ProductResponseDto.class));
                        }
                    }
                    orderResponseDto.setOrderId(ordersModel.getOrderId());
                    orderResponseDto.setProducts(newProductResponseDtoList);
                    orderResponseDto.setUserProfile(modelMapper.map(userProfileResponseDto.getBody().getResponseBody(), UserProfileResponseDto.class));
                    orderResponseDtos.add(orderResponseDto);
                }
                responseDto.setOrders(orderResponseDtos);
            }
            return productResponseDtoList;
        } catch (Exception e) {
            log.error("Error occurred while fetching products: {}", e.getMessage(), e);
            throw new RuntimeException("Error occurred while fetching products", e);
        }
    }

    @Override
    public ProductResponseDto getSingleProduct(Long prodId) {
        log.info("Fetching product with ID: {}", prodId);
        try {
            Optional<ProductModel> product = productRepository.findById(prodId);
            if (product.isPresent()) {
                log.info("Successfully fetched product with ID: {}", prodId);
//                I Think We Need To Fetch the Order Detail Here
//                And Then Manually Append It To the Product Object
//                Since We Don't Have The Order Stored In Here.
//                http://localhost:8083/api/getSingleOrder?orderId=4
//                List orderList = restTemplate.getForObject("http://ORDER-SERVICE/api/getOrdersByProdId?prodId=2", ArrayList.class);
//
//                THIS WILL NOT APPLY CIRCUIT BREAKER AND WILL DIRECTLY GO ON EXECUTING ALL BELOW LINES
//                List<OrdersModel> orderList = new ArrayList<>();
//                try {
//                    orderList = orderServiceExternal.getOrdersByProdId(prodId);
//                    log.info("{}", orderList);
//                } catch (Exception exp) {
//                    log.error("EXCEPTION OCCURRED: {}", exp.getMessage());
//                }
//                TILL ABOVE WILL NOT APPLY CIRCUIT BREAKER AND WILL DIRECTLY GO ON EXECUTING ALL BELOW LINES

                List<OrdersModel> orderList = orderServiceExternal.getOrdersByProdId(prodId);
                List<OrderResponseDto> orderResponseDtos = new ArrayList<>();
//                GET PRODUCT FROM THE GIVEN ID BY DOING findById(prodId);
//                APPLY for LOOP IN THERE FOR PRODUCT IDS AND ANOTHER FOR LOOP FOR orderList;
                for (OrdersModel ordersModel : orderList) {
                    List<ProductResponseDto> productDtoList = new ArrayList<>();
                    ResponseEntity<ResponseDto> userProfileModel;
                    userProfileModel = userProfileServiceExternal.getSingleUserProfile(ordersModel.getUserProfile());
                    log.info("USER PROFILE for ID: {} is {}: ", ordersModel.getUserProfile(), userProfileModel);
                    for (int j = 0; j < ordersModel.getProducts().size(); j++) {
                        Optional<ProductModel> productModel = productRepository.findById(ordersModel.getProducts().get(j));
                        if (productModel.isPresent()) {
                            productDtoList.add(modelMapper.map(productModel, ProductResponseDto.class));
                        }
                    }
                    OrderResponseDto orderResponseDto = new OrderResponseDto();
                    orderResponseDto.setOrderId(ordersModel.getOrderId());
                    orderResponseDto.setProducts(productDtoList);
                    orderResponseDto.setUserProfile(modelMapper.map(userProfileModel.getBody().getResponseBody(), UserProfileResponseDto.class));
                    orderResponseDtos.add(orderResponseDto);
                }
                ProductResponseDto productResponseDto;
                productResponseDto = modelMapper.map(product, ProductResponseDto.class);
                productResponseDto.setOrders(orderResponseDtos);
                return productResponseDto;
            } else {
                log.warn("No product found with ID:: {}", prodId);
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
    public ProductResponseDto getSingleProductMicroService(Long prodId) {
        log.info("Fetching product with ID: {}", prodId);
        try {
            Optional<ProductModel> product = productRepository.findById(prodId);
            if (product.isPresent()) {
                log.info("Successfully fetched product with ID: {}", prodId);
                return modelMapper.map(product, ProductResponseDto.class);
            } else {
                log.warn("No product found with ID {}", prodId);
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
    public ProductResponseDto updateSingleProduct(ProductPostDto productDto, Long prodId) {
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
                    ProductResponseDto returnableProductResponse = new ProductResponseDto();
                    List<OrdersModel> ordersModels = orderServiceExternal.getOrdersByProdId(updatedProduct.getProdId());
                    List<OrderResponseDto> orderResponseDtoList = new ArrayList<>();
                    for (OrdersModel order : ordersModels) {
                        List<ProductResponseDto> productResponseDtoList = new ArrayList<>();
                        ResponseEntity<ResponseDto> userResponseDto = userProfileServiceExternal.getSingleUserProfile(order.getUserProfile());
                        for (Long productIds : order.getProducts()) {
                            Optional<ProductModel> prod = productRepository.findById(productIds);
                            if (prod.isPresent()) {
                                productResponseDtoList.add(modelMapper.map(prod, ProductResponseDto.class));
                            }
                        }
                        OrderResponseDto orderResponseDto = new OrderResponseDto();
                        orderResponseDto.setOrderId(order.getOrderId());
                        orderResponseDto.setProducts(productResponseDtoList);
                        orderResponseDto.setUserProfile(modelMapper.map(userResponseDto.getBody().getResponseBody(), UserProfileResponseDto.class));
                        orderResponseDtoList.add(orderResponseDto);
                    }
                    returnableProductResponse = modelMapper.map(updatedProduct, ProductResponseDto.class);
                    returnableProductResponse.setOrders(orderResponseDtoList);
                    return returnableProductResponse;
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