package com.manaBazar.controller;

import com.manaBazar.entity.PurchaseDetails;
import com.manaBazar.service.PurchaseDetailsService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase-details")
@RequiredArgsConstructor
public class PurchaseDetailsController {

    private final PurchaseDetailsService purchaseDetailsService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllPurchaseDetails() {
        List<PurchaseDetails> purchaseDetails = purchaseDetailsService.getAllPurchaseDetails();
        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Purchase details fetched successfully", purchaseDetails));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getPurchaseDetailsById(@PathVariable Long id) {
        PurchaseDetails purchaseDetails = purchaseDetailsService.getPurchaseDetailsById(id);
        if (purchaseDetails != null) {
            return ResponseEntity
                    .ok(new ApiResponse(200, "SUCCESS", "Purchase details fetched successfully", purchaseDetails));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Purchase details not found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createPurchaseDetails(@RequestBody PurchaseDetails purchaseDetails) {
        PurchaseDetails createdPurchaseDetails = purchaseDetailsService.createPurchaseDetails(purchaseDetails);
        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Purchase details created successfully", createdPurchaseDetails));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updatePurchaseDetails(@PathVariable Long id,
            @RequestBody PurchaseDetails purchaseDetails) {
        PurchaseDetails updatedPurchaseDetails = purchaseDetailsService.updatePurchaseDetails(id, purchaseDetails);
        if (updatedPurchaseDetails != null) {
            return ResponseEntity.ok(
                    new ApiResponse(200, "SUCCESS", "Purchase details updated successfully", updatedPurchaseDetails));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Purchase details not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deletePurchaseDetails(@PathVariable Long id) {
        purchaseDetailsService.deletePurchaseDetails(id);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Purchase details deleted successfully"));
    }
}
