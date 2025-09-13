package com.gloBazaar.productMS.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name= "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   //(Primary Key)

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    private Double price;

    @Column(length = 1000)
    private String description;

    // Link to User (stored as ID only, no direct JPA relation in microservices)
    private Long userId;
}
