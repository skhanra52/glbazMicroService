package com.gloBazaar.userMS.service;

import com.gloBazaar.userMS.client.ProductClient;
import com.gloBazaar.userMS.dto.ProductResponseDTO;
import com.gloBazaar.userMS.dto.UserMapper;
import com.gloBazaar.userMS.dto.UserRequestDTO;
import com.gloBazaar.userMS.dto.UserResponseDTO;
import com.gloBazaar.userMS.entity.User;
import com.gloBazaar.userMS.exception.UserDeletionException;
import com.gloBazaar.userMS.exception.UserNotFoundException;
import com.gloBazaar.userMS.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private UserMapper userMapper;

    private final ProductServiceClientWrapper productServiceClient;


    @Autowired
    public UserService(UserRepository userRepository, UserMapper userMapper, ProductServiceClientWrapper productServiceClient) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.productServiceClient = productServiceClient;
    }

    public List<ProductResponseDTO> getUserProducts(Long userId) {
        return productServiceClient.getProductsByUserId(userId);
    }


    /**
     * Create a user from request DTO, persist it and return response DTO.
     */
    public UserResponseDTO createUser(UserRequestDTO requestDTO) {
        // convert DTO -> entity
        User user = userMapper.fromRequest(requestDTO);

        // persist
        User saved = userRepository.save(user);

        // convert entity -> response DTO and return
        return userMapper.toResponse(saved);
    }

    /**
     * Fetch user by id and return response DTO. Throws UserNotFoundException if absent.
     */
    public UserResponseDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        UserResponseDTO dto = userMapper.toResponse(user);

        // Fetch products from ProductMS via Feign
        List<ProductResponseDTO> products = productClient.getProductsByUserId(userId);
        dto.setProducts(products);

        return dto;
    }


    public UserResponseDTO updateUser( @PathVariable Long userId,
                                       @Valid @RequestBody UserRequestDTO dto){

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        user.setUserName(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setProductIds(dto.getProductIds());
        User saved = userRepository.save(user);

        return userMapper.toResponse(saved);
    }

    /**
     * Delete user by id. Throws UserNotFoundException or UserDeletionException on failure.
     */
    public void deleteUser(Long userId) {
        Optional<User> userOptional = userRepository.findById(userId);

        if (userOptional.isEmpty()) {
            throw new UserNotFoundException(userId);
        }

        try {
            userRepository.deleteById(userId);
        } catch (Exception e) {
            // wrap any lower-level exception in your domain exception
            throw new UserDeletionException(userId);
        }
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> {
                    UserResponseDTO dto = userMapper.toResponse(user);

                    // fetch product details from ProductMS if user has productIds
                    if (user.getProductIds() != null && !user.getProductIds().isEmpty()) {
                        List<ProductResponseDTO> products = productClient.getProductsByIds(user.getProductIds());
                        dto.setProducts(products);
                    } else {
                        dto.setProducts(Collections.emptyList());
                    }

                    return dto;
                })
                .collect(Collectors.toList());
    }


}
