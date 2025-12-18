package com.manaBazar.controller;

import com.manaBazar.dto.request.DeliveryRequestDto;
import com.manaBazar.entity.Delivery;
import com.manaBazar.service.DeliveryService;
import com.manaBazar.utility.ApiResponse;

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
    public ResponseEntity<ApiResponse> getAllDeliveries() {

        List<Delivery> deliveries = deliveryService.getAllDeliveries();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Deliveries fetched successfully", deliveries));
    }

    @GetMapping("/getDeliveryById/{id}")
    public ResponseEntity<ApiResponse> getDeliveryById(@PathVariable Long id) {

        Delivery delivery = deliveryService.getDeliveryById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery fetched successfully", delivery));
    }

    @PostMapping("/createDelivery")
    public ResponseEntity<ApiResponse> createDelivery(@RequestBody Delivery delivery) {

        Delivery createdDelivery = deliveryService.createDelivery(delivery);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery created successfully", createdDelivery));
    }

    @PutMapping("/updateDelivery/{id}")
    public ResponseEntity<ApiResponse> updateDelivery(@Valid @RequestBody DeliveryRequestDto deliveryRequestDto) {

        Delivery updatedDelivery = deliveryService.updateDelivery(deliveryRequestDto);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery updated successfully", updatedDelivery));
    }

    @DeleteMapping("/deleteDelivery/{id}")
    public ResponseEntity<ApiResponse> deleteDelivery(@PathVariable Long id) {

        deliveryService.deleteDelivery(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery deleted successfully"));
    }
}
