package com.cybage.demo.CBT.controllers;

import com.cybage.demo.CBT.constants.GlobalConstants;
import com.cybage.demo.CBT.constants.ProductConstants;
import com.cybage.demo.CBT.dto.ErrorResponseDto;
import com.cybage.demo.CBT.dto.ProductDto;
import com.cybage.demo.CBT.dto.ProductPostDto;
import com.cybage.demo.CBT.dto.ResponseDto;
import com.cybage.demo.CBT.services.IProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "CRUD REST APIs for Product",
        description = "CRUD REST APIs for the CBT Shopping App"
)
@RestController
@RequestMapping(path = "/api/", produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
public class ProductController {
    @Autowired
    private IProductService productService;

    @Operation(
            summary = "Create Product REST API",
            description = "REST API for creating new Product in CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status Created!"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(path = "createProduct")
    public ResponseEntity<ResponseDto> createNewProduct(@Valid @RequestBody ProductPostDto productDto) {
        System.out.println("IN THE CONTROLLER");
        ProductDto product = productService.createProduct(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(GlobalConstants.STATUS_201, ProductConstants.MESSAGE_201_PRODUCT, product));
    }

    @Operation(
            summary = "Get All Products REST API",
            description = "REST API to fetch all Products in CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getAllProducts")
    public ResponseEntity<ResponseDto> getAllProducts() {
        System.out.println("IN THE CONTROLLER");
        List<ProductDto> listOfAllProducts = productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, listOfAllProducts));
    }

    @Operation(
            summary = "Get Single Product REST API",
            description = "REST API to fetch single Product with ID in CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getSingleProduct")
    public ResponseEntity<ResponseDto> getSingleProduct(@RequestParam("prodId") Long prodId) {
        ProductDto product = productService.getSingleProduct(prodId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, product));
    }

    @Operation(
            summary = "Update Product REST API",
            description = "REST API to update Product in CBT Shopping App"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK!"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal Server Error!",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping(path = "updateSingleProduct")
    public ResponseEntity<ResponseDto> updateSingleProduct(@Valid @RequestBody ProductPostDto productDto, @RequestParam("prodId") Long prodId) {
        ProductDto product = productService.updateSingleProduct(productDto, prodId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, product));
    }

    @Operation(
            summary = "Delete Product REST API",
            description = "REST API to delete Product in CBT Shopping App"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "HTTP Status OK!"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal Server Error!",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(path = "deleteProduct")
    public ResponseEntity<ResponseDto> deleteProduct(@RequestParam("prodId") Long prodId) {
        productService.deleteSingleProduct(prodId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new ResponseDto(GlobalConstants.STATUS_204, ProductConstants.DELETE_MESSAGE_PRODUCT, "The Product is Deleted Successfully!"));
    }

}
