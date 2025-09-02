package com.cybage.CBT.userProfile.external.services;

import com.cybage.CBT.userProfile.dto.OrderDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "ORDER-SERVICE")
public interface OrderServiceExternal {

    @GetMapping(path = "/order/getOrdersByUserId")
    public List<OrderDto> getOrdersByUserIdData(@RequestParam("userId") Long userId);

}
