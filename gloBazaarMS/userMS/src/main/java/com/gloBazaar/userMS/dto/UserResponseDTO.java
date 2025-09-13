package com.gloBazaar.userMS.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserResponseDTO {
    private Long id;
    private String userName;
    private String email;
    // new field
    private List<ProductResponseDTO> products;
}
