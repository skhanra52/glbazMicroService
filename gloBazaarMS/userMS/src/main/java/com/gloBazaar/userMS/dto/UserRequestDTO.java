package com.gloBazaar.userMS.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data // used for Lombok generates getters/setters to reduce the boilerplate codes
public class UserRequestDTO {
    @NotBlank(message = "User name is required")
    private String userName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    private List<Long> productIds;
}
