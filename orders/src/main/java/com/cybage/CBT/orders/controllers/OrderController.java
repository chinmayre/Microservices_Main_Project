package com.cybage.CBT.orders.controllers;

import com.cybage.CBT.orders.constants.GlobalConstants;
import com.cybage.CBT.orders.constants.OrderConstants;
import com.cybage.CBT.orders.dto.*;
import com.cybage.CBT.orders.services.IOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "CRUD REST APIs for Order",
        description = "CRUD REST APIs for the CBT Shopping App"
)
@RestController
@RequestMapping(path = "/order/", produces = MediaType.APPLICATION_JSON_VALUE)
public class OrderController {

    @Autowired
    private IOrderService orderService;

    @Autowired
    private Environment environment;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    private OrderExtraDetailsInfoDto orderExtraDetailsInfoDto;

    @Operation(
            summary = "Create Order REST API",
            description = "REST API to create order for CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status Created!"
    )
    //@PreAuthorize("hasRole('ADMIN')")
    @PostMapping(path = "createOrder")
    public ResponseEntity<ResponseDto> createOrder(@RequestBody OrderPostDto orderDto) {
        OrderDto order = orderService.createOrder(orderDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(GlobalConstants.STATUS_201, OrderConstants.MESSAGE_201_ORDER, order));
    }

    @Operation(
            summary = "Get all Orders REST API",
            description = "REST API to get all orders for CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getAllOrder")
    public ResponseEntity<ResponseDto> getAllOrders() {
        List<OrderDto> allOrderList = orderService.getALlOrders();
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, allOrderList));
    }

    @Operation(
            summary = "Get Single Order REST API",
            description = "REST API to get single order with ID for CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getSingleOrder")
    public ResponseEntity<ResponseDto> getSingleOrder(@RequestParam("orderId") Long orderId) {
        OrderDto order = orderService.getSingleOrder(orderId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, order));
    }

    @Operation(
            summary = "Get All Order From Product Id",
            description = "REST API to get all Orders From Product ID for CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getOrdersByProdId")
    public ResponseEntity<List<OrderDto>> getOrdersByProdId(@RequestParam("prodId") Long prodId) {
        List<OrderDto> orderDtoList = orderService.getOrdersByProductId(prodId);
        return ResponseEntity.status(HttpStatus.OK).body(orderDtoList);
    }

    @Operation(
            summary = "Get All Order From Product Id",
            description = "REST API to get all Orders From Product ID for CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getOrdersByUserId")
    public ResponseEntity<List<OrderDto>> getOrdersByUserId(@RequestParam("userId") Long userId) {
        List<OrderDto> orderDtoList = orderService.getOrdersByUserId(userId);
        return ResponseEntity.status(HttpStatus.OK).body(orderDtoList);
    }

    @Operation(summary = "Get Build Info", description = "Get build info that is deployed in orders microservice")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "HTTP Status OK!"), @ApiResponse(responseCode = "500", description = "Internal Server Error!", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))})
    @GetMapping("build-info")
    public ResponseEntity<String> getBuildInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }

    @Operation(summary = "Get Java Version Info", description = "Get java version info that is deployed in orders microservice")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "HTTP Status OK!"), @ApiResponse(responseCode = "500", description = "Internal Server Error!", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))})
    @GetMapping("java-version")
    public ResponseEntity<String> getJavaVersionInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(environment.getProperty("JAVA_HOME"));
    }

    @Operation(summary = "Get Order Contact Info", description = "Get product contact extra info that is deployed in orders microservice")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "HTTP Status OK!"), @ApiResponse(responseCode = "500", description = "Internal Server Error!", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))})
    @GetMapping("order-contact-info")
    public ResponseEntity<OrderExtraDetailsInfoDto> getOrderContactInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(orderExtraDetailsInfoDto);
    }

}
