package com.manaBazar.controller;

import com.manaBazar.dto.request.CustomerRequestDto;
import com.manaBazar.entity.Customer;
import com.manaBazar.service.CustomerService;
import com.manaBazar.utility.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/getAllCustomers")
    public ResponseEntity<ApiResponse> getAllCustomers() {

        List<Customer> customers = customerService.getAllCustomers();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customers fetched successfully", customers));
    }

    @GetMapping("getCustomerById/{id}")
    public ResponseEntity<ApiResponse> getCustomerById(@PathVariable Long id) {

        Customer customer = customerService.getCustomerById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer fetched successfully", customer));
    }

    @PostMapping("/createCustomer")
    public ResponseEntity<ApiResponse> createCustomer(@Valid @RequestBody CustomerRequestDto customerRequest) {

        Customer createdCustomer = customerService.createCustomer(customerRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer created successfully", createdCustomer));
    }

    @PutMapping("/updateCustomer/{id}")
    public ResponseEntity<ApiResponse> updateCustomer(@Valid @RequestBody CustomerRequestDto customerRequest) {

        Customer updatedCustomer = customerService.updateCustomer(customerRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer updated successfully", updatedCustomer));
    }

    @DeleteMapping("/deleteCustomer/{id}")
    public ResponseEntity<ApiResponse> deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Customer deleted successfully"));
    }
}