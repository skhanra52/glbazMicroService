package com.gl.gloBazaar.product.entity;

import com.gl.gloBazaar.user.entity.User;
import jakarta.persistence.*;

@Entity
@Table(name= "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   //(Primary Key)

    @Column(nullable = false)
    private String name;   // Product Name

    @Column(nullable = false)
    private String category;   // Product Category

    @Column(nullable = false)
    private Double price;   // Product Price

    @Column(length = 1000)
    private String description;   // Product Description

    @ManyToOne(fetch = FetchType.LAZY) // prevents heavy eager loading
    @JoinColumn(name = "user_id", nullable = false) // creates user_id in products table
    private User user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
