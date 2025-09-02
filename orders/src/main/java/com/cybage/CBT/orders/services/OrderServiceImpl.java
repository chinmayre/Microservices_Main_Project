package com.cybage.CBT.orders.services;

import com.cybage.CBT.orders.dto.OrderDto;
import com.cybage.CBT.orders.dto.OrderPostDto;
import com.cybage.CBT.orders.dto.ProductDto;
import com.cybage.CBT.orders.entities.OrdersModel;
import com.cybage.CBT.orders.exceptions.OrderNotFoundException;
import com.cybage.CBT.orders.repositories.OrderRepository;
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
            // Fetch UserProfile
            Long userId = orderDto.getUserProfile().getUserId();
            // VERIFY IS THE USER EXISTS FOR THE GIVEN ID
//            UserProfileModel userProfile = userProfileClient.getUserById(userId);

            // Fetch Products
            List<Long> productIds = orderDto.getProducts().stream()
                    .map(ProductDto::getProdId)
                    .collect(Collectors.toList());

            // Verify products exist
//            List<ProductModel> products = productIds.stream()
//                    .map(productClient::getProductById)
//                    .collect(Collectors.toList());

            // Create Order
            OrdersModel order = new OrdersModel();
            order.setUserProfile(userId);
            order.setProducts(productIds);
            order = orderRepository.save(order);
            log.info("MMMMM {} ", order);
            return modelMapper.map(order, OrderDto.class);
        } catch (Exception e) {
            log.error("Failed to create an order: {}", e.getMessage());
            throw new RuntimeException("Failed to create an order: " + e.getMessage(), e);
        }
//        log.info("Creating order for user ID: {}", orderDto.getUserProfile().getUserId());
//        try {
//            OrdersModel orders = orderRepository.save(modelMapper.map(orderDto, OrdersModel.class));
//            log.info("Successfully created order with ID: {}", orders.getOrderId());
//            return modelMapper.map(orders, OrderDto.class);
//        } catch (Exception e) {
//            log.error("Failed to create an order: {}", e.getMessage());
//            throw new RuntimeException("Failed to create an order: " + e.getMessage(), e);
//        }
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

    @Override
    public List<OrderDto> getOrdersByProductId(Long prodId) {
        log.info("Fetching orders with Product ID: {}", prodId);
        try {
            List<OrdersModel> orders = orderRepository.findByProductId(prodId);
            log.info("{} ", orders);
            return orders.stream()
                    .map(order -> modelMapper.map(order, OrderDto.class))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Failed to fetch orders: {}", e.getMessage());
            throw new RuntimeException("Failed to fetch the data! " + e.getMessage(), e);
        }

//        try {
//            List<OrdersModel> orders = orderRepository.findOrdersByProductId(prodId);
//            log.info("Successfully fetched {} orders.", orders.size());
//            return orders.stream().map(order -> modelMapper.map(order, OrderDto.class)).collect(Collectors.toList());
//        } catch (Exception e) {
//            log.error("Failed to Fetch the data with Given Product Id: {}: Error Msg: {}", prodId, e.getMessage());
//            throw new RuntimeException("Failed to Fetch the Orders with Given Product Id: " + e.getMessage(), e);
//        }
//        return null;
    }

    @Override
    public List<OrderDto> getOrdersByUserId(Long userId) {
        log.info("Fetching orders with Product ID: {}", userId);
        List<OrdersModel> orders = orderRepository.findByUserId(userId);
        log.info("{} ", orders);
        return orders.stream()
                .map(order -> modelMapper.map(order, OrderDto.class))
                .collect(Collectors.toList());
    }
}