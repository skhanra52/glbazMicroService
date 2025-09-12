package com.gl.gloBazaar.product.productDTO;

import com.gl.gloBazaar.product.entity.Product;

public class ProductMapper {
    public static ProductDTO toDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setCategory(product.getCategory());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setUserId(product.getUser().getId()); // only expose userId
        return dto;
    }
}
