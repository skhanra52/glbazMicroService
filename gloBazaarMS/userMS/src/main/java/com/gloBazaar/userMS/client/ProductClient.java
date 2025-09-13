package com.gloBazaar.userMS.client;

import com.gloBazaar.userMS.dto.ProductResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "productMS", path = "/api/users")  // matches spring.application.name in productMS
public interface ProductClient {

    @GetMapping("/{userId}/products")
    List<ProductResponseDTO> getProductsByUserId(@PathVariable("userId") Long userId);

    @GetMapping("/products")
    List<ProductResponseDTO> getProductsByIds(@RequestParam("ids") List<Long> ids);

}
