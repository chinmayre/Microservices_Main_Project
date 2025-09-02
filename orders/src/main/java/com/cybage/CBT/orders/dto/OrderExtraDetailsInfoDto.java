package com.cybage.CBT.orders.dto;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "orders")
@Data
public class OrderExtraDetailsInfoDto {

    private String message;
    private Map<String, String> orderContactDetails;
    private List<String> onCallSupport;

}
