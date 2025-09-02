package com.cybage.CBT.userProfile.dto;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "user-profiles")
@Data
public class UserProfileExtraDetailsInfoDto {

    private String message;
    private Map<String, String> userContactDetails;
    private List<String> onCallSupport;

}
