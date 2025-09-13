package com.gloBazaar.productMS.mapper;

import com.gloBazaar.productMS.dto.ProductRequestDTO;
import com.gloBazaar.productMS.dto.ProductResponseDTO;
import com.gloBazaar.productMS.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toEntity(ProductRequestDTO dto);
    ProductResponseDTO toResponseDto(Product entity);
}
