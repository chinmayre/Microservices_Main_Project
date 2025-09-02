package com.cybage.CBT.products.external.services;

import com.cybage.CBT.products.entities.OrdersModel;
import com.cybage.CBT.products.entities.UserProfileModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "ORDER-SERVICE")
public interface OrderServiceExternal {

    @GetMapping("/order/getOrdersByProdId")
    public List<OrdersModel> getOrdersByProdId(@RequestParam("prodId") Long prodId);

}
