package com.manaBazar.controller;

import com.manaBazar.entity.SellerDetails;
import com.manaBazar.service.SellerDetailsService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seller-details")
@RequiredArgsConstructor
public class SellerDetailsController {

    private final SellerDetailsService sellerDetailsService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllSellerDetails() {
        List<SellerDetails> sellerDetails = sellerDetailsService.getAllSellerDetails();
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Seller details fetched successfully", sellerDetails));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getSellerDetailsById(@PathVariable Long id) {
        SellerDetails sellerDetails = sellerDetailsService.getSellerDetailsById(id);
        if (sellerDetails != null) {
            return ResponseEntity
                    .ok(new ApiResponse(200, "SUCCESS", "Seller details fetched successfully", sellerDetails));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Seller details not found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createSellerDetails(@RequestBody SellerDetails sellerDetails) {
        SellerDetails createdSellerDetails = sellerDetailsService.createSellerDetails(sellerDetails);
        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Seller details created successfully", createdSellerDetails));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateSellerDetails(@PathVariable Long id,
            @RequestBody SellerDetails sellerDetails) {
        SellerDetails updatedSellerDetails = sellerDetailsService.updateSellerDetails(id, sellerDetails);
        if (updatedSellerDetails != null) {
            return ResponseEntity
                    .ok(new ApiResponse(200, "SUCCESS", "Seller details updated successfully", updatedSellerDetails));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Seller details not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteSellerDetails(@PathVariable Long id) {
        sellerDetailsService.deleteSellerDetails(id);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Seller details deleted successfully"));
    }
}
