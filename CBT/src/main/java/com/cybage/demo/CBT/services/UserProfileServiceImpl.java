package com.cybage.demo.CBT.services;

import com.cybage.demo.CBT.dto.UserPostDto;
import com.cybage.demo.CBT.dto.UserProfileDto;
import com.cybage.demo.CBT.entities.UserProfileModel;
import com.cybage.demo.CBT.exceptions.CustomDatabaseException;
import com.cybage.demo.CBT.exceptions.UserNotFoundException;
import com.cybage.demo.CBT.repositories.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserProfileServiceImpl implements IUserProfileService {
    private static final Logger log = LoggerFactory.getLogger(UserProfileServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public UserProfileDto createUserProfile(UserPostDto userProfileDto) {
        log.info("Creating user profile for email: {}", userProfileDto.getUserEmail());
        try {
            UserProfileModel userProfile = userRepository.save(modelMapper.map(userProfileDto, UserProfileModel.class));
            log.info("Successfully created user profile with ID: {}", userProfile.getUserId());
            return modelMapper.map(userProfile, UserProfileDto.class);
        } catch (Exception e) {
            log.error("Failed to save user profile: {}", e.getMessage());
            throw new CustomDatabaseException("Failed To Save Entity: " + e.getMessage(), e);
        }
    }

    @Override
    public UserProfileDto getSingleUserProfile(Long userId) {
        log.info("Fetching user profile with ID: {}", userId);
        try {
            Optional<UserProfileModel> userProfile = userRepository.findById(userId);
            if (userProfile.isPresent()) {
                log.info("User profile found with ID: {}", userId);
                return modelMapper.map(userProfile, UserProfileDto.class);
            } else {
                log.warn("No user found with ID: {}", userId);
                throw new UserNotFoundException("No Such User Found for the Given Id: " + userId);
            }
        } catch (UserNotFoundException exp) {
            throw exp;
        } catch (Exception e) {
            log.error("Error occurred while fetching user profile: {}", e.getMessage());
            throw new RuntimeException("Error occurred while fetching data: " + e.getMessage(), e);
        }
    }

    @Override
    public List<UserProfileDto> getAllUserProfile() {
        log.info("Fetching all user profiles");
        try {
            List<UserProfileDto> userProfiles = userRepository.findAll()
                    .stream()
                    .map(user -> modelMapper.map(user, UserProfileDto.class))
                    .collect(Collectors.toList());
            log.info("Successfully fetched {} user profiles", userProfiles.size());
            return userProfiles;
        } catch (Exception e) {
            log.error("Error occurred while fetching all user profiles: {}", e.getMessage());
            throw new RuntimeException("Error occurred while fetching the data: " + e.getMessage(), e);
        }
    }

    @Override
    public UserProfileDto updateUserProfile(UserPostDto userProfileDto, Long userId) {
        log.info("Updating user profile with ID: {}", userId);
        try {
            Optional<UserProfileModel> userProfile = userRepository.findById(userId);
            if (userProfile.isPresent()) {
                UserProfileModel userProfileModel = userProfile.get();
                userProfileModel.setUserName(userProfileDto.getUserName());
                userProfileModel.setUserEmail(userProfileDto.getUserEmail());
                userProfileModel.setUserContactNo(userProfileDto.getUserContactNo());
                userProfileModel.setUserPassword(userProfileDto.getUserPassword());

                try {
                    UserProfileModel updatedUserProfile = userRepository.save(userProfileModel);
                    log.info("Successfully updated user profile with ID: {}", updatedUserProfile.getUserId());
                    return modelMapper.map(updatedUserProfile, UserProfileDto.class);
                } catch (Exception e) {
                    log.error("Failed to save updated user profile: {}", e.getMessage());
                    throw new CustomDatabaseException("Failed To Save the Updated Entity: " + e.getMessage(), e);
                }
            } else {
                log.warn("No user found with ID: {}", userId);
                throw new UserNotFoundException("No such user found with given Id: " + userId);
            }
        } catch (CustomDatabaseException | UserNotFoundException exp) {
            throw exp;
        } catch (Exception e) {
            log.error("Failed to update user profile: {}", e.getMessage());
            throw new RuntimeException("Failed to update due to Technical Reason: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteUserProfile(Long userId) {
        log.info("Deleting user profile with ID: {}", userId);
        try {
            if (!userRepository.existsById(userId)) {
                log.warn("No user found with ID: {}", userId);
                throw new UserNotFoundException("No such user exists with given Id: " + userId);
            } else {
                userRepository.deleteById(userId);
                log.info("Successfully deleted user profile with ID: {}", userId);
            }
        } catch (UserNotFoundException exp) {
            throw exp;
        } catch (Exception e) {
            log.error("Failed to delete user profile: {}", e.getMessage());
            throw new RuntimeException("Failed to delete the data: " + e.getMessage(), e);
        }
    }
}