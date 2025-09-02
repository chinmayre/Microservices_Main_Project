package com.cybage.demo.CBT.controllers;

import com.cybage.demo.CBT.constants.GlobalConstants;
import com.cybage.demo.CBT.constants.OrderConstants;
import com.cybage.demo.CBT.dto.OrderDto;
import com.cybage.demo.CBT.dto.OrderPostDto;
import com.cybage.demo.CBT.dto.ResponseDto;
import com.cybage.demo.CBT.entities.OrdersModel;
import com.cybage.demo.CBT.services.IOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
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
@RequestMapping(path = "/api/", produces = MediaType.APPLICATION_JSON_VALUE)
public class OrderController {

    @Autowired
    private IOrderService orderService;

    @Operation(
            summary = "Create Order REST API",
            description = "REST API to create order for CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status Created!"
    )
//    @PreAuthorize("hasRole('ADMIN')")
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
//    @PreAuthorize("hasRole('ADMIN')")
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
//    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping(path = "getSingleOrder")
    public ResponseEntity<ResponseDto> getSingleOrder(@RequestParam("orderId") Long orderId) {
        OrderDto order = orderService.getSingleOrder(orderId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, order));
    }

}
