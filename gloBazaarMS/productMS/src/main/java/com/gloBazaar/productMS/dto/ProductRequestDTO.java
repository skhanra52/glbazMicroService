package com.gloBazaar.productMS.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ProductRequestDTO {
    private String name;
    private String category;
    private double price;
    private String description;
    private Long userId; // owner
}
