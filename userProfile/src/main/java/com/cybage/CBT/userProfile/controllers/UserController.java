package com.cybage.CBT.userProfile.controllers;

import com.cybage.CBT.userProfile.constants.GlobalConstants;
import com.cybage.CBT.userProfile.constants.UserConstants;
import com.cybage.CBT.userProfile.dto.*;
import com.cybage.CBT.userProfile.services.IUserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@Tag(
        name = "CRUD REST APIs for UserProfile",
        description = "CRUD REST APIs for the CBT Shopping App"
)
@RestController
@RequestMapping(path = "/user/", produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private IUserProfileService userProfileService;

    @Value("${build.version}")
    private String buildVersion;

    private Environment environment;

    private UserProfileExtraDetailsInfoDto userProfileExtraDetailsInfoDto;

    @Autowired
    public UserController(IUserProfileService userProfileService, Environment environment, UserProfileExtraDetailsInfoDto userProfileExtraDetailsInfoDto) {
        this.userProfileService = userProfileService;
        this.environment = environment;
        this.userProfileExtraDetailsInfoDto = userProfileExtraDetailsInfoDto;
    }

    @Operation(
            summary = "Create User Profile REST API",
            description = "REST API to create new User Profile inside CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status Created!"
    )
//    @PreAuthorize("hasRole('USER')")
    @PostMapping(path = "createUserProfile")
    public ResponseEntity<ResponseDto> createUserProfile(@Valid @RequestBody UserPostDto userProfileDto) {
        if (Objects.isNull(userProfileDto) || userProfileDto.getUserName().isEmpty() || userProfileDto.getUserEmail().isEmpty() || userProfileDto.getUserPassword().isEmpty() || userProfileDto.getUserContactNo().isEmpty() || Objects.isNull(userProfileDto.getUserName()) || Objects.isNull(userProfileDto.getUserEmail()) || Objects.isNull(userProfileDto.getUserPassword()) || Objects.isNull(userProfileDto.getUserContactNo())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseDto(GlobalConstants.STATUS_400, GlobalConstants.MESSAGE_400, userProfileDto));
        }
        UserProfileDto userProfile = userProfileService.createUserProfile(userProfileDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(GlobalConstants.STATUS_201, UserConstants.MESSAGE_201_USER, userProfile));
    }

    @Operation(
            summary = "Get All User Profiles REST API",
            description = "REST API to get all User Profiles inside CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
//    @PreAuthorize("hasRole('USER')")
    @GetMapping(path = "getAllUserProfile")
    public ResponseEntity<ResponseDto> getAllUserProfileData() {
        List<UserProfileResponseDto> allUserProfiles = userProfileService.getAllUserProfile();
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, allUserProfiles));
    }

    @Operation(
            summary = "Get Single User Profile REST API",
            description = "REST API to get single User Profile form ID inside CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
//    @PreAuthorize("hasRole('USER')")
    @GetMapping(path = "getSingleUserProfile")
    public ResponseEntity<ResponseDto> getSingleUserProfileData(@RequestParam("userId") Long userId) {
        UserProfileResponseDto userProfile = userProfileService.getSingleUserProfile(userId);
        log.info("USER PROFILE FOR ID: {} is {}", userId, userProfile);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, userProfile));
    }

    @Operation(
            summary = "Get Single User Profile REST API",
            description = "REST API to get single User Profile form ID inside CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
//    @PreAuthorize("hasRole('USER')")
    @GetMapping(path = "getSingleUserProfileMicroService")
    public ResponseEntity<ResponseDto> getSingleUserProfileMicroService(@RequestParam("userId") Long userId) {
        UserProfileResponseDto userProfile = userProfileService.getSingleUserProfileMicroService(userId);
        log.info("USER PROFILE FOR ID: {} is {}", userId, userProfile);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, GlobalConstants.MESSAGE_200, userProfile));
    }

    @Operation(
            summary = "Update User Profile REST API",
            description = "REST API to update User Profile inside CBT Shopping App"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK!"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal Server Error!",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
//    @PreAuthorize("hasRole('USER')")
    @PutMapping(path = "updateUserProfile")
    public ResponseEntity<ResponseDto> updateUserProfile(@Valid @RequestBody UserPostDto userProfileDto, @RequestParam("userId") Long userId) {
        UserProfileResponseDto userProfile = userProfileService.updateUserProfile(userProfileDto, userId);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(GlobalConstants.STATUS_200, UserConstants.UPDATE_MESSAGE_USER, userProfile));
    }

    @Operation(
            summary = "Delete User Profile REST API",
            description = "REST API to delete User Profile inside CBT Shopping App"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "HTTP Status OK!"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal Server Error!",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
//    @PreAuthorize("hasRole('USER')")
    @DeleteMapping(path = "deleteUserProfile")
    public ResponseEntity<ResponseDto> deleteUserProfile(@RequestParam("userId") Long userId) {
        userProfileService.deleteUserProfile(userId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new ResponseDto(GlobalConstants.STATUS_204, UserConstants.DELETE_MESSAGE_USER, "User is Successfully Deleted!"));
    }

    @Operation(
            summary = "Get Build Version of User Profile",
            description = "Get build info that is deployed in user profile microservice"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK!"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal Server Error!",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @GetMapping("build-info")
    public ResponseEntity<String> getBuildInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }

    @Operation(
            summary = "Get Java Version",
            description = "Get java version info of user profile microservice"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status OK!"
    )
    @GetMapping("java-version")
    public ResponseEntity<String> getJavaVersionInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(environment.getProperty("JAVA_HOME"));
    }

    @Operation(
            summary = "Get User Profile Extra Info",
            description = "Get extra detail info of user profile microservice"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK!"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal Server Error!",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @GetMapping("user-contact-info")
    public ResponseEntity<UserProfileExtraDetailsInfoDto> getUserProfileExtraInfo() {
        return ResponseEntity.status(HttpStatus.OK).body(userProfileExtraDetailsInfoDto);
    }

}
