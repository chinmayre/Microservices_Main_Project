package com.cybage.demo.CBT.services;

import com.cybage.demo.CBT.dto.OrderDto;
import com.cybage.demo.CBT.dto.OrderPostDto;
import com.cybage.demo.CBT.entities.OrdersModel;

import java.util.List;

public interface IOrderService {

    public OrderDto createOrder(OrderPostDto orderDto);

    public List<OrderDto> getALlOrders();

    public OrderDto getSingleOrder(Long orderId);

}
