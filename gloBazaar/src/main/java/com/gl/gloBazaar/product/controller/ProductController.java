package com.gl.gloBazaar.product.controller;

import com.gl.gloBazaar.product.entity.Product;
import com.gl.gloBazaar.product.productDTO.ProductDTO;
import com.gl.gloBazaar.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/{userId}/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@PathVariable Long userId,
                                                    @RequestBody Product product) {
        ProductDTO productDTO = productService.createProduct(userId, product);
        return new ResponseEntity<>(productDTO, HttpStatus.CREATED);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProduct(@PathVariable Long userId,
                                              @PathVariable Long productId) {
        Product product = productService.getProductById(userId, productId);
        return ResponseEntity.ok(product);
    }

}
