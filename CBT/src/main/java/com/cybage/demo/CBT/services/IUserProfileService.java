package com.cybage.demo.CBT.services;

import com.cybage.demo.CBT.dto.UserPostDto;
import com.cybage.demo.CBT.dto.UserProfileDto;

import java.util.List;

public interface IUserProfileService {

    public UserProfileDto createUserProfile(UserPostDto userProfileDto);

    public UserProfileDto getSingleUserProfile(Long userId);

    public List<UserProfileDto> getAllUserProfile();

    public UserProfileDto updateUserProfile(UserPostDto userProfileDto, Long userId);

    public void deleteUserProfile(Long userId);

}
