package com.cybage.CBT.products.controllers;

import com.cybage.CBT.products.constants.GlobalConstants;
import com.cybage.CBT.products.constants.ProductConstants;
import com.cybage.CBT.products.dto.*;
import com.cybage.CBT.products.services.IProductService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Tag(name = "CRUD REST APIs for Product", description = "CRUD REST APIs for the CBT Shopping App")
@RestController
@RequestMapping(path = "/prod/", produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
public class ProductController {
    private static final Logger log = LoggerFactory.getLogger(ProductController.class);
    private IProductService productService;

    @Value("${build.version}")
    private String buildVersion;

    private Environment environment;

    private ProductExtraDetailsInfoDto productExtraDetailsInfoDto;

    @Autowired
    public ProductController(IProductService productService, Environment environment, ProductExtraDetailsInfoDto productExtraDetailsInfoDto) {
        this.productService = productService;
        this.environment = environment;
        this.productExtraDetailsInfoDto = productExtraDetailsInfoDto;
    }

    @Operation(summary = "Create Product REST API", description = "REST API for creating new Product in CBT Shopping App")
    @ApiResponse(responseCode = "201", description = "HTTP Status Created!")
    //@PreAuthorize("hasRole('ADMIN')")
    @PostMapping(path = "createProduct")
    public ResponseEntity<ResponseDto> createNewProduct(@Valid @RequestBody ProductPostDto productDto) {
        System.out.println("IN THE CONTROLLER");
        ProductDto product = productService.createProduct(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(GlobalConstants.STATUS_201, ProductConstants.MESSAGE_201_PRODUCT, product));
    }

    @Operation(summary = "Get All Products REST API", description = "REST API to fetch all Products in CBT Shopping App")
    @ApiResponse(responseCode = "200", description = "HTTP Status OK!")
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getAllProducts")
    public ResponseEntity<ResponseDto> getAllProducts() {
        System.out.println("IN THE CONTROLLER");
        List<ProductResponseDto> listOfAllProducts = productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, listOfAllProducts));
    }

    @Operation(summary = "Get Single Product REST API", description = "REST API to fetch single Product with ID in CBT Shopping App")
    @ApiResponse(responseCode = "200", description = "HTTP Status OK!")
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getSingleProduct")
//    @CircuitBreaker(name = "orderProductBreaker", fallbackMethod = "orderProductFallback")
//    @Retry(name = "orderProductRetry", fallbackMethod = "orderProductFallback")
//    @RateLimiter(name = "orderProductRateLimiter", fallbackMethod = "orderProductFallback")
    public ResponseEntity<ResponseDto> getSingleProduct(@RequestParam("prodId") Long prodId) {
        ProductResponseDto product = productService.getSingleProduct(prodId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, product));
    }

    public ResponseEntity<ResponseDto> orderProductFallback(Exception exception) {
        log.info("Fallback is executed because Order Service has failed or is down: {}", exception.getMessage());
        return new ResponseEntity<>(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, new ProductResponseDto(23123L, "Dummy", "Dummy Description", 1000, new ArrayList<>())), HttpStatus.OK);
        /// RETURN DUMMY RESPONSE-DTO WHERE PRODUCT LIST IS A DUMMY LIST or ORDER LIST IN THOSE PRODUCTS IS A DUMMY LIST
//        return null;
    }

    @Operation(summary = "Get Single Product MicroService REST API", description = "REST API to fetch single Product with ID in CBT Shopping App")
    @ApiResponse(responseCode = "200", description = "HTTP Status OK!")
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getSingleProductMicroService")
    public ResponseEntity<ResponseDto> getSingleProductMicroService(@RequestParam("prodId") Long prodId) {
        ProductResponseDto product = productService.getSingleProductMicroService(prodId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, product));
    }

    @Operation(summary = "Update Product REST API", description = "REST API to update Product in CBT Shopping App")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "HTTP Status OK!"), @ApiResponse(responseCode = "500", description = "Internal Server Error!", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))})
    //@PreAuthorize("hasRole('ADMIN')")
    @PutMapping(path = "updateSingleProduct")
    public ResponseEntity<ResponseDto> updateSingleProduct(@Valid @RequestBody ProductPostDto productDto, @RequestParam("prodId") Long prodId) {
        ProductResponseDto product = productService.updateSingleProduct(productDto, prodId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, product));
    }

    @Operation(summary = "Delete Product REST API", description = "REST API to delete Product in CBT Shopping App")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "HTTP Status OK!"), @ApiResponse(responseCode = "500", description = "Internal Server Error!", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))})
//    //@PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(path = "deleteProduct")
    public ResponseEntity<ResponseDto> deleteProduct(@RequestParam("prodId") Long prodId) {
        productService.deleteSingleProduct(prodId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new ResponseDto(GlobalConstants.STATUS_204, ProductConstants.DELETE_MESSAGE_PRODUCT, "The Product is Deleted Successfully!"));
    }

    @Operation(summary = "Get Build Info", description = "Get build info that is deployed in products microservice")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "HTTP Status OK!"), @ApiResponse(responseCode = "500", description = "Internal Server Error!", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))})
    @GetMapping("build-info")
    public ResponseEntity<String> getBuildInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }

    @Operation(summary = "Get Java Version Info", description = "Get java version info that is deployed in products microservice")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "HTTP Status OK!"), @ApiResponse(responseCode = "500", description = "Internal Server Error!", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))})
    @GetMapping("java-version")
    public ResponseEntity<String> getJavaVersionInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(environment.getProperty("JAVA_HOME"));
    }

    @Operation(summary = "Get Product Contact Info", description = "Get product contact extra info that is deployed in products microservice")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "HTTP Status OK!"), @ApiResponse(responseCode = "500", description = "Internal Server Error!", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))})
    @GetMapping("prod-contact-info")
    public ResponseEntity<ProductExtraDetailsInfoDto> getProductContactInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(productExtraDetailsInfoDto);
    }

}
