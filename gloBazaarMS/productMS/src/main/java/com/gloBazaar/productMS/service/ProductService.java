package com.gloBazaar.productMS.service;

import com.gloBazaar.productMS.dto.ProductRequestDTO;
import com.gloBazaar.productMS.dto.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO createProduct(ProductRequestDTO dto);
    ProductResponseDTO getProductById(Long id);
    List<ProductResponseDTO> getProductsByUserId(Long userId);
    List<ProductResponseDTO> getAllProducts();
    void deleteProduct(Long id);
}
