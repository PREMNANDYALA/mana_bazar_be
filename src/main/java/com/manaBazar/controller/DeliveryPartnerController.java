package com.manaBazar.controller;

import com.manaBazar.dto.request.DeliveryPartnerRequestDto;
import com.manaBazar.entity.DeliveryPartner;
import com.manaBazar.service.DeliveryPartnerService;
import com.manaBazar.utility.ApiResponse;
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
    public ResponseEntity<ApiResponse> getAllDeliveryPartners() {

        List<DeliveryPartner> deliveryPartners = deliveryPartnerService.getAllDeliveryPartners();

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Delivery partners fetched successfully", deliveryPartners));
    }

    @GetMapping("/getDeliveryPartnerById/{id}")
    public ResponseEntity<ApiResponse> getDeliveryPartnerById(@PathVariable Integer id) {

        DeliveryPartner deliveryPartner = deliveryPartnerService.getDeliveryPartnerById(id);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Delivery partner fetched successfully", deliveryPartner));
    }

    @PostMapping("/createDeliveryPartner")
    public ResponseEntity<ApiResponse> createDeliveryPartner(
            @RequestBody DeliveryPartnerRequestDto deliveryPartnerRequest) {

        DeliveryPartner createdDeliveryPartner = deliveryPartnerService.createDeliveryPartner(deliveryPartnerRequest);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Delivery partner created successfully", createdDeliveryPartner));
    }

    @PutMapping("/updateDeliveryPartner")
    public ResponseEntity<ApiResponse> updateDeliveryPartner(
            @RequestBody DeliveryPartnerRequestDto deliveryPartnerRequest) {

        DeliveryPartner updatedDeliveryPartner = deliveryPartnerService.updateDeliveryPartner(deliveryPartnerRequest);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Delivery partner updated successfully", updatedDeliveryPartner));
    }

    @DeleteMapping("/deleteDeliveryPartner/{id}")
    public ResponseEntity<ApiResponse> deleteDeliveryPartner(@PathVariable Integer id) {

        deliveryPartnerService.deleteDeliveryPartner(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Delivery partner deleted successfully"));
    }
}
