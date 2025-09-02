package com.cybage.CBT.userProfile.services;

import com.cybage.CBT.userProfile.dto.UserPostDto;
import com.cybage.CBT.userProfile.dto.UserProfileDto;
import com.cybage.CBT.userProfile.dto.UserProfileResponseDto;

import java.util.List;

public interface IUserProfileService {

    public UserProfileDto createUserProfile(UserPostDto userProfileDto);

    public UserProfileResponseDto getSingleUserProfile(Long userId);

    public UserProfileResponseDto getSingleUserProfileMicroService(Long userId);

    public List<UserProfileResponseDto> getAllUserProfile();

    public UserProfileResponseDto updateUserProfile(UserPostDto userProfileDto, Long userId);

    public void deleteUserProfile(Long userId);

}
