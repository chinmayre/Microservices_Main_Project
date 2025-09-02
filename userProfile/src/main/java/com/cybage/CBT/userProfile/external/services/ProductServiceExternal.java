package com.cybage.CBT.userProfile.external.services;

import com.cybage.CBT.userProfile.dto.ResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductServiceExternal {

    @GetMapping(path = "/prod/getSingleProductMicroService")
    public ResponseEntity<ResponseDto> getSingleProductById(@RequestParam("prodId") Long prodId);

}
