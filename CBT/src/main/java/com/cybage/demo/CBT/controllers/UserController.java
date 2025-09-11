package com.cybage.demo.CBT.controllers;

import com.cybage.demo.CBT.constants.GlobalConstants;
import com.cybage.demo.CBT.constants.UserConstants;
import com.cybage.demo.CBT.dto.ErrorResponseDto;
import com.cybage.demo.CBT.dto.ResponseDto;
import com.cybage.demo.CBT.dto.UserPostDto;
import com.cybage.demo.CBT.dto.UserProfileDto;
import com.cybage.demo.CBT.services.IUserProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@Tag(
        name = "CRUD REST APIs for UserProfile",
        description = "CRUD REST APIs for the CBT Shopping App"
)
@RestController
@RequestMapping(path = "/api/", produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
public class UserController {

    @Autowired
    private IUserProfileService userProfileService;

    @Operation(
            summary = "Create User Profile REST API",
            description = "REST API to create new User Profile inside CBT Shopping App"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status Created!"
    )
    @PreAuthorize("hasRole('USER')")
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
    @PreAuthorize("hasRole('USER')")
    @GetMapping(path = "getAllUserProfile")
    public ResponseEntity<ResponseDto> getAllUserProfileData() {
        List<UserProfileDto> allUserProfiles = userProfileService.getAllUserProfile();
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
    @PreAuthorize("hasRole('USER')")
    @GetMapping(path = "getSingleUserProfile")
    public ResponseEntity<ResponseDto> getSingleUserProfile(@RequestParam("userId") Long userId) {
        UserProfileDto userProfile = userProfileService.getSingleUserProfile(userId);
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
    @PreAuthorize("hasRole('USER')")
    @PutMapping(path = "updateUserProfile")
    public ResponseEntity<ResponseDto> updateUserProfile(@Valid @RequestBody UserPostDto userProfileDto, @RequestParam("userId") Long userId) {
        UserProfileDto userProfile = userProfileService.updateUserProfile(userProfileDto, userId);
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
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping(path = "deleteUserProfile")
    public ResponseEntity<ResponseDto> deleteUserProfile(@RequestParam("userId") Long userId) {
        userProfileService.deleteUserProfile(userId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new ResponseDto(GlobalConstants.STATUS_204, UserConstants.DELETE_MESSAGE_USER, "User is Successfully Deleted!"));
    }

}
