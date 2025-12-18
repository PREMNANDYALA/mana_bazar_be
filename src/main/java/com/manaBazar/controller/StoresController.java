package com.manaBazar.controller;

import com.manaBazar.entity.Stores;
import com.manaBazar.service.StoresService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stores")
@RequiredArgsConstructor
public class StoresController {

    private final StoresService storesService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllStores() {
        List<Stores> stores = storesService.getAllStores();
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores fetched successfully", stores));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getStoresById(@PathVariable Integer id) {
        Stores stores = storesService.getStoresById(id);
        if (stores != null) {
            return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores fetched successfully", stores));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Stores not found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createStores(@RequestBody Stores stores) {
        Stores createdStores = storesService.createStores(stores);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores created successfully", createdStores));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateStores(@PathVariable Integer id, @RequestBody Stores stores) {
        Stores updatedStores = storesService.updateStores(id, stores);
        if (updatedStores != null) {
            return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores updated successfully", updatedStores));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Stores not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteStores(@PathVariable Integer id) {
        storesService.deleteStores(id);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores deleted successfully"));
    }
}
