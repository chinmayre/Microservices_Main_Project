package com.cybage.CBT.products.external.services;

import com.cybage.CBT.products.dto.ResponseDto;
import com.cybage.CBT.products.dto.UserProfileDto;
import com.cybage.CBT.products.dto.UserProfileResponseDto;
import com.cybage.CBT.products.entities.UserProfileModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "USER-SERVICE")
public interface UserProfileServiceExternal {

    @GetMapping("/user/getSingleUserProfileMicroService")
    public ResponseEntity<ResponseDto> getSingleUserProfile(@RequestParam("userId") Long userId);

}
