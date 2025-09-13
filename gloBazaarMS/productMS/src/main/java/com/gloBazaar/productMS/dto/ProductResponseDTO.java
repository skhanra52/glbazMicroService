package com.gloBazaar.productMS.dto;

import lombok.*;

@Data
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductResponseDTO {
    private Long id;
    private String name;
    private String category;
    private double price;
    private String description;
    private Long userId;
}
