package com.cybage.demo.CBT.services;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.cybage.demo.CBT.dto.UserPostDto;
import com.cybage.demo.CBT.dto.UserProfileDto;
import com.cybage.demo.CBT.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.modelmapper.ModelMapper;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private IUserProfileService userProfileService;

    @Test
    public void testUserProfileCreation() {
        UserPostDto userPostProfileDto = new UserPostDto();
        userPostProfileDto.setUserName("Chinmay");
        userPostProfileDto.setUserEmail("chinmay@test.com");
        userPostProfileDto.setUserContactNo("9404372648");
        userPostProfileDto.setUserPassword("Chin@123");

        UserProfileDto userProfileDto = new UserProfileDto();
        userProfileDto.setUserId(1L);
        userProfileDto.setUserName("Chinmay");
        userProfileDto.setUserEmail("chinmay@test.com");
        userProfileDto.setUserPassword("Chin@123");
        userProfileDto.setUserContactNo("9404372648");
    }

}
