package com.gloBazaar.userMS.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "User name is required")
    @Column(name = "user_name", nullable = false, length = 255)
    private String userName;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    // Just store product IDs as a JSON string or comma-separated string
    @ElementCollection
    @CollectionTable(name = "products", joinColumns = @JoinColumn(name = "userId"))
    @Column(name = "product_id")
    private List<Long> productIds = new ArrayList<>();
}
