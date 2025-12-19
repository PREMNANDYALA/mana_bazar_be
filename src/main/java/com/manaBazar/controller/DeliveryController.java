package com.manaBazar.controller;

import com.manaBazar.dto.request.DeliveryRequestDto;
import com.manaBazar.entity.Delivery;
import com.manaBazar.service.DeliveryService;
import com.manaBazar.utility.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/delivery")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @GetMapping("/getAllDeliveries")
    @Operation(summary = "Get all deliveries", description = "Responsible for fetching all deliveries")
    public ResponseEntity<ApiResponse> getAllDeliveries() {

        List<Delivery> deliveries = deliveryService.getAllDeliveries();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Deliveries fetched successfully", deliveries));
    }

    @GetMapping("/getDeliveryById/{id}")
    @Operation(summary = "Get delivery by id", description = "Responsible for fetching delivery by id")
    public ResponseEntity<ApiResponse> getDeliveryById(@PathVariable Long id) {

        Delivery delivery = deliveryService.getDeliveryById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery fetched successfully", delivery));
    }

    @PostMapping("/createDelivery")
    @Operation(summary = "Create delivery", description = "Responsible for creating a new delivery")
    public ResponseEntity<ApiResponse> createDelivery(@RequestBody Delivery delivery) {

        Delivery createdDelivery = deliveryService.createDelivery(delivery);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery created successfully", createdDelivery));
    }

    @PutMapping("/updateDelivery/{id}")
    @Operation(summary = "Update delivery", description = "Responsible for updating an existing delivery")
    public ResponseEntity<ApiResponse> updateDelivery(@Valid @RequestBody DeliveryRequestDto deliveryRequestDto) {

        Delivery updatedDelivery = deliveryService.updateDelivery(deliveryRequestDto);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery updated successfully", updatedDelivery));
    }

    @DeleteMapping("/deleteDelivery/{id}")
    @Operation(summary = "Delete delivery", description = "Responsible for deleting an existing delivery")
    public ResponseEntity<ApiResponse> deleteDelivery(@PathVariable Long id) {

        deliveryService.deleteDelivery(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery deleted successfully"));
    }
}
