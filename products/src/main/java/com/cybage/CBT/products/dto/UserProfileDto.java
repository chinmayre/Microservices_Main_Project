package com.cybage.CBT.products.dto;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Schema(
        name = "User Profile",
        description = "Schema to hold User Profile Information"
)
@Data
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "userId")
public class UserProfileDto {
    private Long userId;
    @Schema(
            description = "Name of the User", example = "John Doe"
    )
    @NotEmpty(message = "Name cannot be null or empty")
    private String userName;
    @Schema(
            description = "Email of the User", example = "johndoe@test.com"
    )
    @NotEmpty(message = "Email cannot be null or empty")
    @Email(message = "Email address should be a valid value")
    private String userEmail;
    @Schema(
            description = "Password of the User", example = "*******"
    )
    @NotEmpty(message = "Password cannot be null or empty")
    @Size(min = 5, message = "Password should be more than 5 characters")
    private String userPassword;
    @Schema(
            description = "Contact of the User", example = "9078563412"
    )
    @NotEmpty(message = "Contact cannot be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile Number must be 10 digits")
    private String userContactNo;
    private List<OrderDto> ordersOfUser;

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

    public List<OrderDto> getOrdersOfUser() {
        return ordersOfUser;
    }

    public void setOrdersOfUser(List<OrderDto> ordersOfUser) {
        this.ordersOfUser = ordersOfUser;
    }
}
