package com.cybage.CBT.userProfile.services;

import com.cybage.CBT.userProfile.dto.*;
import com.cybage.CBT.userProfile.entities.UserProfileModel;
import com.cybage.CBT.userProfile.exceptions.CustomDatabaseException;
import com.cybage.CBT.userProfile.exceptions.UserNotFoundException;
import com.cybage.CBT.userProfile.external.services.OrderServiceExternal;
import com.cybage.CBT.userProfile.external.services.ProductServiceExternal;
import com.cybage.CBT.userProfile.repositories.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    @Autowired
    private OrderServiceExternal orderServiceExternal;

    @Autowired
    private ProductServiceExternal productServiceExternal;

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
    public UserProfileResponseDto getSingleUserProfile(Long userId) {
        log.info("Fetching user profile with ID: {}", userId);
        try {
            Optional<UserProfileModel> userProfile = userRepository.findById(userId);
            if (userProfile.isPresent()) {
                log.info("User profile found with ID: {}", userId);
                List<OrderDto> orderDtoList = orderServiceExternal.getOrdersByUserIdData(userId);
                List<OrderResponseDto> orderResponseDtos = new ArrayList<>();
                for (OrderDto orderDto : orderDtoList) {
                    List<ProductResponseDto> productResponseDtos = new ArrayList<>();
                    List<Long> productListIds = orderDto.getProducts();
                    for (Long productListId : productListIds) {
                        ResponseEntity<ResponseDto> productResponse = productServiceExternal.getSingleProductById(productListId);
                        productResponseDtos.add(modelMapper.map(productResponse.getBody().getResponseBody(), ProductResponseDto.class));
                    }
                    OrderResponseDto orderResponseDto = new OrderResponseDto();
                    orderResponseDto.setOrderId(orderDto.getOrderId());
                    orderResponseDto.setProducts(productResponseDtos);
                    orderResponseDto.setUserProfile(modelMapper.map(userProfile, UserProfileResponseDto.class));
                    orderResponseDtos.add(orderResponseDto);
                }
                UserProfileResponseDto userProfileResponseDto = new UserProfileResponseDto();
                userProfileResponseDto = modelMapper.map(userProfile, UserProfileResponseDto.class);
                userProfileResponseDto.setOrdersOfUser(orderResponseDtos);
                return userProfileResponseDto;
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
    public UserProfileResponseDto getSingleUserProfileMicroService(Long userId) {
        log.info("Fetching user profile with ID: {}", userId);
        try {
            Optional<UserProfileModel> userProfile = userRepository.findById(userId);
            if (userProfile.isPresent()) {
                return modelMapper.map(userProfile, UserProfileResponseDto.class);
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
    public List<UserProfileResponseDto> getAllUserProfile() {
        log.info("Fetching all user profiles");
        try {
            List<UserProfileResponseDto> userProfiles = userRepository.findAll()
                    .stream()
                    .map(user -> modelMapper.map(user, UserProfileResponseDto.class))
                    .collect(Collectors.toList());
            log.info("Successfully fetched {} user profiles", userProfiles.size());
            for(int k=0; k< userProfiles.size(); k++) {
                List<OrderDto> orderDtoList = orderServiceExternal.getOrdersByUserIdData(userProfiles.get(k).getUserId());
                List<OrderResponseDto> orderResponseDtos = new ArrayList<>();
                for (OrderDto orderDto : orderDtoList) {
                UserProfileModel userProfileModel = userRepository.findById(orderDto.getUserProfile()).get();
                    List<ProductResponseDto> productResponseDtos = new ArrayList<>();
                    List<Long> productListIds = orderDto.getProducts();
                    for (Long productListId : productListIds) {
                        ResponseEntity<ResponseDto> productResponse = productServiceExternal.getSingleProductById(productListId);
                        productResponseDtos.add(modelMapper.map(productResponse.getBody().getResponseBody(), ProductResponseDto.class));
                    }
                    OrderResponseDto orderResponseDto = new OrderResponseDto();
                    orderResponseDto.setOrderId(orderDto.getOrderId());
                    orderResponseDto.setProducts(productResponseDtos);
                    orderResponseDto.setUserProfile(modelMapper.map(userProfileModel, UserProfileResponseDto.class));
                    orderResponseDtos.add(orderResponseDto);
                }
                UserProfileResponseDto userProfileResponseDto = new UserProfileResponseDto();
                userProfileResponseDto = modelMapper.map(userProfiles.get(k), UserProfileResponseDto.class);
                userProfileResponseDto.setOrdersOfUser(orderResponseDtos);
                userProfiles.set(k, userProfileResponseDto);
            }
            return userProfiles;
        } catch (Exception e) {
            log.error("Error occurred while fetching all user profiles: {}", e.getMessage());
            throw new RuntimeException("Error occurred while fetching the data: " + e.getMessage(), e);
        }
    }

    @Override
    public UserProfileResponseDto updateUserProfile(UserPostDto userProfileDto, Long userId) {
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
                    List<OrderDto> orderDtoList = orderServiceExternal.getOrdersByUserIdData(userId);
                    List<OrderResponseDto> orderResponseDtos = new ArrayList<>();
                    for (OrderDto orderDto : orderDtoList) {
                        List<ProductResponseDto> productResponseDtos = new ArrayList<>();
                        List<Long> productListIds = orderDto.getProducts();
                        for (Long productListId : productListIds) {
                            ResponseEntity<ResponseDto> productResponse = productServiceExternal.getSingleProductById(productListId);
                            productResponseDtos.add(modelMapper.map(productResponse.getBody().getResponseBody(), ProductResponseDto.class));
                        }
                        OrderResponseDto orderResponseDto = new OrderResponseDto();
                        orderResponseDto.setOrderId(orderDto.getOrderId());
                        orderResponseDto.setProducts(productResponseDtos);
                        orderResponseDto.setUserProfile(modelMapper.map(updatedUserProfile, UserProfileResponseDto.class));
                        orderResponseDtos.add(orderResponseDto);
                    }
                    UserProfileResponseDto userProfileResponseDto = new UserProfileResponseDto();
                    userProfileResponseDto = modelMapper.map(userProfile, UserProfileResponseDto.class);
                    userProfileResponseDto.setOrdersOfUser(orderResponseDtos);
                    return userProfileResponseDto;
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