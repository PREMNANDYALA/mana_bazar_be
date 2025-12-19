package com.manaBazar.controller;

import com.manaBazar.dto.request.ProductTypeRequestDto;
import com.manaBazar.entity.ProductType;
import com.manaBazar.service.ProductTypeService;
import com.manaBazar.utility.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productType")
@RequiredArgsConstructor
public class ProductTypeController {

    private final ProductTypeService productTypeService;

    @GetMapping("/getAllProductTypes")
    public ResponseEntity<ApiResponse> getAllProductTypes() {

        List<ProductType> productTypes = productTypeService.getAllProductTypes();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Product types fetched successfully", productTypes));
    }

    @GetMapping("/getProductTypeById/{id}")
    public ResponseEntity<ApiResponse> getProductTypeById(@PathVariable Integer id) {

        ProductType productType = productTypeService.getProductTypeById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Product type fetched successfully", productType));
    }

    @PostMapping("/createProductType")
    public ResponseEntity<ApiResponse> createProductType(@Valid @RequestBody ProductTypeRequestDto productTypeRequest) {

        ProductType createdProductType = productTypeService.createProductType(productTypeRequest);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Product type created successfully", createdProductType));
    }

    @PutMapping("/updateProductType")
    public ResponseEntity<ApiResponse> updateProductType(@Valid @RequestBody ProductTypeRequestDto productTypeRequest) {

        ProductType updatedProductType = productTypeService.updateProductType(productTypeRequest);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Product type updated successfully", updatedProductType));
    }

    @DeleteMapping("/deleteProductType/{id}")
    public ResponseEntity<ApiResponse> deleteProductType(@PathVariable Integer id) {

        productTypeService.deleteProductType(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Product type deleted successfully"));
    }
}
