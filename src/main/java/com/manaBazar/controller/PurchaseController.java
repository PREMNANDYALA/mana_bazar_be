package com.manaBazar.controller;

import com.manaBazar.entity.Purchase;
import com.manaBazar.service.PurchaseService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase")
@RequiredArgsConstructor
public class PurchaseController {

    private final PurchaseService purchaseService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllPurchases() {
        List<Purchase> purchases = purchaseService.getAllPurchases();
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Purchases fetched successfully", purchases));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getPurchaseById(@PathVariable Long id) {
        Purchase purchase = purchaseService.getPurchaseById(id);
        if (purchase != null) {
            return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Purchase fetched successfully", purchase));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Purchase not found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createPurchase(@RequestBody Purchase purchase) {
        Purchase createdPurchase = purchaseService.createPurchase(purchase);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Purchase created successfully", createdPurchase));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updatePurchase(@PathVariable Long id, @RequestBody Purchase purchase) {
        Purchase updatedPurchase = purchaseService.updatePurchase(id, purchase);
        if (updatedPurchase != null) {
            return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Purchase updated successfully", updatedPurchase));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Purchase not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deletePurchase(@PathVariable Long id) {
        purchaseService.deletePurchase(id);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Purchase deleted successfully"));
    }
}
