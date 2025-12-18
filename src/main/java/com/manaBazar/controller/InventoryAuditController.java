package com.manaBazar.controller;

import com.manaBazar.entity.InventoryAudit;
import com.manaBazar.service.InventoryAuditService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventoryAudit")
@RequiredArgsConstructor
public class InventoryAuditController {

    private final InventoryAuditService inventoryAuditService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllInventoryAudits() {

        List<InventoryAudit> inventoryAudits = inventoryAuditService.getAllInventoryAudits();

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Inventory audits fetched successfully", inventoryAudits));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getInventoryAuditById(@PathVariable Long id) {

        InventoryAudit inventoryAudit = inventoryAuditService.getInventoryAuditById(id);

        if (inventoryAudit != null) {
            return ResponseEntity
                    .ok(new ApiResponse(200, "SUCCESS", "Inventory audit fetched successfully", inventoryAudit));
        }

        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Inventory audit not found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createInventoryAudit(@RequestBody InventoryAudit inventoryAudit) {
        InventoryAudit createdInventoryAudit = inventoryAuditService.createInventoryAudit(inventoryAudit);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Inventory audit created successfully", createdInventoryAudit));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateInventoryAudit(@PathVariable Long id,
            @RequestBody InventoryAudit inventoryAudit) {
        InventoryAudit updatedInventoryAudit = inventoryAuditService.updateInventoryAudit(id, inventoryAudit);

        if (updatedInventoryAudit != null) {
            return ResponseEntity
                    .ok(new ApiResponse(200, "SUCCESS", "Inventory audit updated successfully", updatedInventoryAudit));
        }

        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Inventory audit not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteInventoryAudit(@PathVariable Long id) {
        inventoryAuditService.deleteInventoryAudit(id);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Inventory audit deleted successfully"));
    }
}
