package com.manaBazar.controller;

import com.manaBazar.dto.request.InventoryRequestDto;
import com.manaBazar.entity.Inventory;
import com.manaBazar.service.InventoryService;
import com.manaBazar.utility.ApiResponse;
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
    public ResponseEntity<ApiResponse> getAllInventories() {

        List<Inventory> inventories = inventoryService.getAllInventories();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventories fetched successfully", inventories));
    }

    @GetMapping("/getInventoryById/{id}")
    public ResponseEntity<ApiResponse> getInventoryById(@PathVariable Long id) {

        Inventory inventory = inventoryService.getInventoryById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory fetched successfully", inventory));
    }

    @PostMapping("/createInventory")
    public ResponseEntity<ApiResponse> createInventory(@RequestBody InventoryRequestDto inventoryRequest) {

        Inventory createdInventory = inventoryService.createInventory(inventoryRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory created successfully", createdInventory));
    }

    @PutMapping("/updateInventory")
    public ResponseEntity<ApiResponse> updateInventory(@RequestBody InventoryRequestDto inventoryRequest) {

        Inventory updatedInventory = inventoryService.updateInventory(inventoryRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory updated successfully", updatedInventory));
    }

    @DeleteMapping("/deleteInventory/{id}")
    public ResponseEntity<ApiResponse> deleteInventory(@PathVariable Long id) {

        inventoryService.deleteInventory(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory deleted successfully"));
    }
}
