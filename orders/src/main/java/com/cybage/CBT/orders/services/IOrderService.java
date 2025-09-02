package com.cybage.CBT.orders.services;

import com.cybage.CBT.orders.dto.OrderDto;
import com.cybage.CBT.orders.dto.OrderPostDto;

import java.util.List;

public interface IOrderService {

    public OrderDto createOrder(OrderPostDto orderDto);

    public List<OrderDto> getALlOrders();

    public OrderDto getSingleOrder(Long orderId);

    public List<OrderDto> getOrdersByProductId(Long prodId);

    public List<OrderDto> getOrdersByUserId(Long userId);

}
