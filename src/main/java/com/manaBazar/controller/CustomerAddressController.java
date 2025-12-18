package com.manaBazar.controller;

import com.manaBazar.dto.request.CustomerAddressRequestDto;
import com.manaBazar.entity.CustomerAddress;
import com.manaBazar.service.CustomerAddressService;
import com.manaBazar.utility.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customerAddress")
@RequiredArgsConstructor
public class CustomerAddressController {

    private final CustomerAddressService customerAddressService;

    @GetMapping("/getAllCustomerAddresses")
    public ResponseEntity<ApiResponse> getAllCustomerAddresses() {

        List<CustomerAddress> customerAddresses = customerAddressService.getAllCustomerAddresses();

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Customer addresses fetched successfully", customerAddresses));
    }

    @GetMapping("getCustomerAddressById/{id}")
    public ResponseEntity<ApiResponse> getCustomerAddressById(@PathVariable Long id) {

        CustomerAddress customerAddress = customerAddressService.getCustomerAddressById(id);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Customer address fetched successfully", customerAddress));
    }

    @PostMapping("/createCustomerAddress")
    public ResponseEntity<ApiResponse> createCustomerAddress(
            @Valid @RequestBody CustomerAddressRequestDto customerAddressRequest) {

        CustomerAddress createdCustomerAddress = customerAddressService.createCustomerAddress(customerAddressRequest);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Customer address created successfully", createdCustomerAddress));
    }

    @PutMapping("/updateCustomerAddress/{id}")
    public ResponseEntity<ApiResponse> updateCustomerAddress(
            @Valid @RequestBody CustomerAddressRequestDto customerAddressRequest) {

        CustomerAddress updatedCustomerAddress = customerAddressService.updateCustomerAddress(customerAddressRequest);

        return ResponseEntity
                .ok(new ApiResponse(200, "SUCCESS", "Customer address updated successfully", updatedCustomerAddress));
    }

    @DeleteMapping("/deleteCustomerAddress/{id}")
    public ResponseEntity<ApiResponse> deleteCustomerAddress(@PathVariable Long id) {

        customerAddressService.deleteCustomerAddress(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer address deleted successfully"));
    }
}
