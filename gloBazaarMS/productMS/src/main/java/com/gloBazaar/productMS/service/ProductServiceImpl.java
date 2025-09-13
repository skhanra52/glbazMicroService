package com.gloBazaar.productMS.service;

import com.gloBazaar.productMS.dto.ProductRequestDTO;
import com.gloBazaar.productMS.dto.ProductResponseDTO;
import com.gloBazaar.productMS.entity.Product;
import com.gloBazaar.productMS.exception.ProductDeletionException;
import com.gloBazaar.productMS.exception.ProductNotFoundException;
import com.gloBazaar.productMS.mapper.ProductMapper;
import com.gloBazaar.productMS.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product with ID " + id + " not found"));
        return productMapper.toResponseDto(product);
    }

    @Override
    public List<ProductResponseDTO> getProductsByUserId(Long userId) {
        return productRepository.findByUserId(userId)
                .stream()
                .map(productMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        Product product = productMapper.toEntity(dto);
        return productMapper.toResponseDto(productRepository.save(product));
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductDeletionException("Cannot delete. Product with ID " + id + " does not exist.");
        }
        productRepository.deleteById(id);
    }

}
