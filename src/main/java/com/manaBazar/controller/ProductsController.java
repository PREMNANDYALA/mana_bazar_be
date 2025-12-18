package com.manaBazar.controller;

import com.manaBazar.entity.Products;
import com.manaBazar.service.ProductsService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductsController {

    private final ProductsService productsService;

    @GetMapping("/getAllProducts")
    public ResponseEntity<ApiResponse> getAllProducts() {

        List<Products> products = productsService.getAllProducts();

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse(200, "SUCCESS", "Products fetched successfully", products));
    }

    @GetMapping("/getProductsById/{id}")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable Integer id) {

        Products products = productsService.getProductById(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse(200, "SUCCESS", "Product fetched successfully", products));
    }

    @PostMapping("/createProduct")
    public ResponseEntity<ApiResponse> createProducts(@RequestBody Products products) {

        Products createdProducts = productsService.createProducts(products);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(200, "SUCCESS", "Product created successfully", createdProducts));
    }

    @PutMapping("updateProduct/{id}")
    public ResponseEntity<ApiResponse> updateProducts(@PathVariable Integer id, @RequestBody Products products) {

        Products updatedProducts = productsService.updateProducts(id, products);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse(200, "SUCCESS", "Product updated successfully", updatedProducts));
    }

    @DeleteMapping("/deleteProduct/{id}")
    public ResponseEntity<ApiResponse> deleteProducts(@PathVariable Integer id) {

        productsService.deleteProducts(id);

        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse(200, "SUCCESS", "Product deleted successfully"));
    }
}
