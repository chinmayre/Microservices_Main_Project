package com.cybage.demo.CBT.controllers;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.cybage.demo.CBT.constants.GlobalConstants;
import com.cybage.demo.CBT.constants.UserConstants;
import com.cybage.demo.CBT.dto.ResponseDto;
import com.cybage.demo.CBT.dto.UserPostDto;
import com.cybage.demo.CBT.dto.UserProfileDto;
import com.cybage.demo.CBT.services.IUserProfileService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class UserControllerTest {
    @InjectMocks
    private UserController userController;

    @Mock
    private IUserProfileService userProfileService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateUserProfile() {
        UserPostDto userPostDto = new UserPostDto();
        userPostDto.setUserName("John Doe");
        userPostDto.setUserEmail("johndoe@test.com");
        userPostDto.setUserPassword("password123");
        userPostDto.setUserContactNo("1234567890");

        UserProfileDto userProfileDto = new UserProfileDto();
        userProfileDto.setUserId(1L);
        userProfileDto.setUserName("John Doe");
        userProfileDto.setUserEmail("johndoe@test.com");
        userProfileDto.setUserPassword("password123");
        userProfileDto.setUserContactNo("1234567890");

        when(userProfileService.createUserProfile(any(UserPostDto.class))).thenReturn(userProfileDto);

        ResponseEntity<ResponseDto> response = userController.createUserProfile(userPostDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(GlobalConstants.STATUS_201, response.getBody().getStatusCode());
        assertEquals(UserConstants.MESSAGE_201_USER, response.getBody().getStatusMessage());
        assertEquals(userProfileDto, response.getBody().getResponseBody());
    }

    @Test
    public void testGetAllUserProfileData() {
        UserProfileDto userProfileDto = new UserProfileDto();
        userProfileDto.setUserId(1L);
        userProfileDto.setUserName("John Doe");

        when(userProfileService.getAllUserProfile()).thenReturn(List.of(userProfileDto));

        ResponseEntity<ResponseDto> response = userController.getAllUserProfileData();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(GlobalConstants.STATUS_200, response.getBody().getStatusCode());
//        assertEquals(userProfileDto, ((List<UserProfileDto>) response.getBody().getResponseBody()).get(0));
    }

    @Test
    public void testGetSingleUserProfile() {
        UserProfileDto userProfileDto = new UserProfileDto();
        userProfileDto.setUserId(1L);
        userProfileDto.setUserName("John Doe");

        when(userProfileService.getSingleUserProfile(anyLong())).thenReturn(userProfileDto);

        ResponseEntity<ResponseDto> response = userController.getSingleUserProfile(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(GlobalConstants.STATUS_200, response.getBody().getStatusCode());
        assertEquals(userProfileDto, response.getBody().getResponseBody());
    }

    @Test
    public void testUpdateUserProfile() {
        UserPostDto userPostDto = new UserPostDto();
        userPostDto.setUserName("John Doe Updated");
        userPostDto.setUserEmail("johnupdated@test.com");
        userPostDto.setUserPassword("newpassword123");
        userPostDto.setUserContactNo("0987654321");

        UserProfileDto userProfileDto = new UserProfileDto();
        userProfileDto.setUserId(1L);
        userProfileDto.setUserName("John Doe Updated");

        when(userProfileService.updateUserProfile(any(UserPostDto.class), anyLong())).thenReturn(userProfileDto);

        ResponseEntity<ResponseDto> response = userController.updateUserProfile(userPostDto, 1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(GlobalConstants.STATUS_200, response.getBody().getStatusCode());
        assertEquals(UserConstants.UPDATE_MESSAGE_USER, response.getBody().getStatusMessage());
        assertEquals(userProfileDto, response.getBody().getResponseBody());
    }

    @Test
    public void testDeleteUserProfile() {
        doNothing().when(userProfileService).deleteUserProfile(anyLong());

        // Act
        ResponseEntity<ResponseDto> response = userController.deleteUserProfile(1L);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(GlobalConstants.STATUS_200, response.getBody().getStatusCode());
        assertEquals(UserConstants.DELETE_MESSAGE_USER, response.getBody().getStatusMessage());
    }

    @Test
    public void testCreateUserProfileWithInvalidInputs() {
        UserPostDto userPostDto = new UserPostDto();
        userPostDto.setUserName("");
        userPostDto.setUserEmail("invalidemail");
        userPostDto.setUserPassword("short");
        userPostDto.setUserContactNo("123");

        ResponseEntity<ResponseDto> response = userController.createUserProfile(userPostDto);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(GlobalConstants.MESSAGE_400, response.getBody().getStatusMessage());
        assertEquals(userPostDto, (response.getBody().getResponseBody()));
    }


}
