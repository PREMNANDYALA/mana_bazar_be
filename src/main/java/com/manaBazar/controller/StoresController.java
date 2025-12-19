package com.manaBazar.controller;

import com.manaBazar.dto.request.StoreRequestDto;
import com.manaBazar.entity.Stores;
import com.manaBazar.service.StoresService;
import com.manaBazar.utility.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/store")
@RequiredArgsConstructor
public class StoresController {

    private final StoresService storesService;

    @GetMapping("/getAllStores")
    @Operation(summary = "Get all stores", description = "Responsible for fetching all stores")
    public ResponseEntity<ApiResponse> getAllStores() {
        List<Stores> stores = storesService.getAllStores();
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores fetched successfully", stores));
    }

    @GetMapping("/getStoresById/{id}")
    @Operation(summary = "Get stores by id", description = "Responsible for fetching stores by id")
    public ResponseEntity<ApiResponse> getStoresById(@PathVariable Integer id) {

        Stores stores = storesService.getStoresById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores fetched successfully", stores));
    }

    @PostMapping("/createStore")
    @Operation(summary = "Create stores", description = "Responsible for creating a new store")
    public ResponseEntity<ApiResponse> createStores(@RequestBody StoreRequestDto storeRequest) {

        Stores createdStores = storesService.createStores(storeRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores created successfully", createdStores));
    }

    @PutMapping("updateStore/{id}")
    @Operation(summary = "Update stores", description = "Responsible for updating an existing store")
    public ResponseEntity<ApiResponse> updateStores(@RequestBody StoreRequestDto storeRequest) {

        Stores updatedStores = storesService.updateStores(storeRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores updated successfully", updatedStores));
    }

    @DeleteMapping("/deleteStore/{id}")
    @Operation(summary = "Delete stores", description = "Responsible for deleting an existing store")
    public ResponseEntity<ApiResponse> deleteStores(@PathVariable Integer id) {

        storesService.deleteStores(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Stores deleted successfully"));
    }
}
