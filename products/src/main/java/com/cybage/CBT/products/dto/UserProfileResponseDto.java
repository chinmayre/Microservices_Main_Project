package com.cybage.CBT.products.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserProfileResponseDto {

    private Long userId;
    private String userName;
    private String userEmail;
    private String userPassword;
    private String userContactNo;

    public UserProfileResponseDto(Long userId, String userName, String userEmail, String userPassword, String userContactNo, List<OrderResponseDto> ordersOfUser) {
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.userPassword = userPassword;
        this.userContactNo = userContactNo;
        this.ordersOfUser = ordersOfUser;
    }

    public UserProfileResponseDto() {
    }

    private List<OrderResponseDto> ordersOfUser;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getUserContactNo() {
        return userContactNo;
    }

    public void setUserContactNo(String userContactNo) {
        this.userContactNo = userContactNo;
    }

    public List<OrderResponseDto> getOrdersOfUser() {
        return ordersOfUser;
    }

    public void setOrdersOfUser(List<OrderResponseDto> ordersOfUser) {
        this.ordersOfUser = ordersOfUser;
    }
}
