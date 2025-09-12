package com.gl.gloBazaar.product.service;

import com.gl.gloBazaar.product.entity.Product;
import com.gl.gloBazaar.product.exception.ResourceNotFoundException;
import com.gl.gloBazaar.product.productDTO.ProductDTO;
import com.gl.gloBazaar.product.productDTO.ProductMapper;
import com.gl.gloBazaar.product.repository.ProductRepository;
import com.gl.gloBazaar.user.entity.User;
import com.gl.gloBazaar.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    public ProductDTO createProduct(Long userId, Product product) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        product.setUser(user);
        Product savedProduct = productRepository.save(product);

        return ProductMapper.toDTO(savedProduct);
    }

    public Product getProductById(Long userId, Long productId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        return productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
    }
}
