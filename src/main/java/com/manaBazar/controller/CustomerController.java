package com.manaBazar.controller;

import com.manaBazar.dto.request.CustomerRequestDto;
import com.manaBazar.entity.Customer;
import com.manaBazar.service.CustomerService;
import com.manaBazar.utility.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/getAllCustomers")
    @Operation(summary = "Get all customers", description = "Responsible for fetching all customers")
    public ResponseEntity<ApiResponse> getAllCustomers() {

        List<Customer> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customers fetched successfully", customers));
    }

    @GetMapping("getCustomerById/{id}")
    @Operation(summary = "Get customer by id", description = "Responsible for fetching customer by id")
    public ResponseEntity<ApiResponse> getCustomerById(@PathVariable Long id) {

        Customer customer = customerService.getCustomerById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer fetched successfully", customer));
    }

    @PostMapping("/createCustomer")
    @Operation(summary = "Create customer", description = "Responsible for creating a new customer")
    public ResponseEntity<ApiResponse> createCustomer(@Valid @RequestBody CustomerRequestDto customerRequest) {

        Customer createdCustomer = customerService.createCustomer(customerRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer created successfully", createdCustomer));
    }

    @PutMapping("/updateCustomer/{id}")
    @Operation(summary = "Update customer", description = "Responsible for updating an existing customer")
    public ResponseEntity<ApiResponse> updateCustomer(@Valid @RequestBody CustomerRequestDto customerRequest) {

        Customer updatedCustomer = customerService.updateCustomer(customerRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer updated successfully", updatedCustomer));
    }

    @DeleteMapping("/deleteCustomer/{id}")
    @Operation(summary = "Delete customer", description = "Responsible for deleting an existing customer")
    public ResponseEntity<ApiResponse> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer deleted successfully"));
    }
}