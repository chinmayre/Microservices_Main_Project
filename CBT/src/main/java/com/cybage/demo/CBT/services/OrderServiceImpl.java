package com.cybage.demo.CBT.services;

import com.cybage.demo.CBT.dto.OrderDto;
import com.cybage.demo.CBT.dto.OrderPostDto;
import com.cybage.demo.CBT.entities.OrdersModel;
import com.cybage.demo.CBT.exceptions.OrderNotFoundException;
import com.cybage.demo.CBT.repositories.OrderRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements IOrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public OrderDto createOrder(OrderPostDto orderDto) {
        log.info("Creating order for user ID: {}", orderDto.getUserProfile().getUserId());
        try {
            OrdersModel orders = orderRepository.save(modelMapper.map(orderDto, OrdersModel.class));
            log.info("Successfully created order with ID: {}", orders.getOrderId());
            return modelMapper.map(orders, OrderDto.class);
        } catch (Exception e) {
            log.error("Failed to create an order: {}", e.getMessage());
            throw new RuntimeException("Failed to create an order: " + e.getMessage(), e);
        }
    }

    @Override
    public List<OrderDto> getALlOrders() {
        log.info("Fetching all orders");
        try {
            List<OrderDto> orders = orderRepository.findAll().stream()
                    .map(ord -> modelMapper.map(ord, OrderDto.class))
                    .collect(Collectors.toList());
            log.info("Successfully fetched {} orders", orders.size());
            return orders;
        } catch (Exception e) {
            log.error("Failed to fetch orders: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch the data! " + e.getMessage(), e);
        }
    }

    @Override
    public OrderDto getSingleOrder(Long orderId) {
        log.info("Fetching order with ID: {}", orderId);
        try {
            Optional<OrdersModel> order = orderRepository.findById(orderId);
            if (order.isPresent()) {
                log.info("Order found with ID: {}", orderId);
                return modelMapper.map(order, OrderDto.class);
            } else {
                log.warn("No order found with ID: {}", orderId);
                throw new OrderNotFoundException("No order exists with the given ID: " + orderId);
            }
        } catch (OrderNotFoundException exp) {
            throw exp;
        } catch (Exception e) {
            log.error("Failed to fetch order with ID {}: {}", orderId, e.getMessage());
            throw new RuntimeException("Failed to fetch the data " + e.getMessage(), e);
        }
    }
}