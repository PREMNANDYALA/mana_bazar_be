package com.manaBazar.controller;

import com.manaBazar.dto.request.DeliveryPartnerRequestDto;
import com.manaBazar.entity.DeliveryPartner;
import com.manaBazar.service.DeliveryPartnerService;
import com.manaBazar.utility.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/deliveryPartner")
@RequiredArgsConstructor
public class DeliveryPartnerController {

    private final DeliveryPartnerService deliveryPartnerService;

    @GetMapping("/getAllDeliveryPartners")
    @Operation(summary = "Get all delivery partners", description = "Responsible for fetching all delivery partners")
    public ResponseEntity<ApiResponse> getAllDeliveryPartners() {

        List<DeliveryPartner> deliveryPartners = deliveryPartnerService.getAllDeliveryPartners();

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Delivery partners fetched successfully", deliveryPartners));
    }

    @GetMapping("/getDeliveryPartnerById/{id}")
    @Operation(summary = "Get delivery partner by id", description = "Responsible for fetching delivery partner by id")
    public ResponseEntity<ApiResponse> getDeliveryPartnerById(@PathVariable Integer id) {

        DeliveryPartner deliveryPartner = deliveryPartnerService.getDeliveryPartnerById(id);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Delivery partner fetched successfully", deliveryPartner));
    }

    @PostMapping("/createDeliveryPartner")
    @Operation(summary = "Create delivery partner", description = "Responsible for creating a new delivery partner")
    public ResponseEntity<ApiResponse> createDeliveryPartner(
            @RequestBody DeliveryPartnerRequestDto deliveryPartnerRequest) {

        DeliveryPartner createdDeliveryPartner = deliveryPartnerService.createDeliveryPartner(deliveryPartnerRequest);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Delivery partner created successfully", createdDeliveryPartner));
    }

    @PutMapping("/updateDeliveryPartner")
    @Operation(summary = "Update delivery partner", description = "Responsible for updating an existing delivery partner")
    public ResponseEntity<ApiResponse> updateDeliveryPartner(
            @RequestBody DeliveryPartnerRequestDto deliveryPartnerRequest) {

        DeliveryPartner updatedDeliveryPartner = deliveryPartnerService.updateDeliveryPartner(deliveryPartnerRequest);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Delivery partner updated successfully", updatedDeliveryPartner));
    }

    @DeleteMapping("/deleteDeliveryPartner/{id}")
    @Operation(summary = "Delete delivery partner", description = "Responsible for deleting an existing delivery partner")
    public ResponseEntity<ApiResponse> deleteDeliveryPartner(@PathVariable Integer id) {

        deliveryPartnerService.deleteDeliveryPartner(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery partner deleted successfully"));
    }
}
