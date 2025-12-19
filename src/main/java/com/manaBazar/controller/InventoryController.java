package com.manaBazar.controller;

import com.manaBazar.dto.request.InventoryRequestDto;
import com.manaBazar.dto.response.StoreInventoryResponseDto;
import com.manaBazar.entity.Inventory;
import com.manaBazar.service.InventoryService;
import com.manaBazar.utility.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/getAllInventories")
    @Operation(summary = "Get all inventories", description = "Responsible for fetching all inventories")
    public ResponseEntity<ApiResponse> getAllInventories() {

        List<Inventory> inventories = inventoryService.getAllInventories();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventories fetched successfully", inventories));
    }

    @GetMapping("/getInventoryById/{id}")
    @Operation(summary = "Get inventory by id", description = "Responsible for fetching inventory by id")
    public ResponseEntity<ApiResponse> getInventoryById(@PathVariable Long id) {

        Inventory inventory = inventoryService.getInventoryById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory fetched successfully", inventory));
    }

    @PostMapping("/createInventory")
    @Operation(summary = "Create inventory", description = "Responsible for creating a new inventory")
    public ResponseEntity<ApiResponse> createInventory(@RequestBody InventoryRequestDto inventoryRequest) {

        inventoryService.createInventory(inventoryRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory created successfully"));
    }

    @PutMapping("/updateInventory")
    @Operation(summary = "Update inventory", description = "Responsible for updating an existing inventory")
    public ResponseEntity<ApiResponse> updateInventory(@RequestBody InventoryRequestDto inventoryRequest) {

        Inventory updatedInventory = inventoryService.updateInventory(inventoryRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory updated successfully", updatedInventory));
    }

    @DeleteMapping("/deleteInventory/{id}")
    @Operation(summary = "Delete inventory", description = "Responsible for deleting an existing inventory")
    public ResponseEntity<ApiResponse> deleteInventory(@PathVariable Long id) {

        inventoryService.deleteInventory(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory deleted successfully"));
    }

    @GetMapping("/getInventoryByStoreId/{storeId}")
    @Operation(summary = "Get inventory by store id", description = "Responsible for fetching inventory by store id")
    public ResponseEntity<ApiResponse> getInventoryByStoreId(@PathVariable Integer storeId) {

        StoreInventoryResponseDto storeInventoryResponse = inventoryService.getInventoryByStoreId(storeId);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Inventories fetched successfully", storeInventoryResponse));
    }

}
