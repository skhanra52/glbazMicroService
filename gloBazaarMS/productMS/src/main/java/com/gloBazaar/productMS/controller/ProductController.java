package com.gloBazaar.productMS.controller;

import com.gloBazaar.productMS.dto.ProductRequestDTO;
import com.gloBazaar.productMS.dto.ProductResponseDTO;
import com.gloBazaar.productMS.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class ProductController {

    @Autowired
    ProductService productService;

    // http://localhost:2021/api/users/2/products
    @GetMapping("/{userId}/products")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByUserId(@PathVariable Long userId) {
        List<ProductResponseDTO> products = productService.getProductsByUserId(userId);
        return ResponseEntity.ok(products);
    }

    //http://localhost:2021/api/users/3/products/26
    @GetMapping("/{userId}/products/{productId}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long userId,
                                                             @PathVariable Long productId) {
        return ResponseEntity.ok(productService.getProductById(productId));
    }

    //http://localhost:2021/api/users/3/products
    // api body
    // {
    //  "name": "Macbook pro M3",
    //  "category": "Laptop",
    //  "price": 1200.00,
    //  "description": "Latest Apple Macbook Pro with M3 chip",
    //  "userId": 3
    //}
    @PostMapping("/{userId}/products")
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO dto) {
        ProductResponseDTO created = productService.createProduct(dto);
        System.out.println("Saving product: " + created);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

//    @GetMapping
//    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
//        return ResponseEntity.ok(productService.getAllProducts());
//    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
//        productService.deleteProduct(id);
//        return ResponseEntity.ok("Product with ID " + id + " deleted successfully.");
//    }
}
