package com.gl.gloBazaar.user.userDTO;

import com.gl.gloBazaar.user.entity.User;

import java.util.stream.Collectors;

public class UserMapper {

    public static UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUserName(user.getUserName());
        dto.setEmail(user.getEmail());

        // Convert product list -> list of IDs
        dto.setProductIds(
                user.getProducts().stream()
                        .map(product -> product.getId())
                        .collect(Collectors.toList())
        );

        return dto;
    }
}
