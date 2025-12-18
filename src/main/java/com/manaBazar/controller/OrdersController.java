package com.manaBazar.controller;

import com.manaBazar.dto.request.OrderRequestDto;
import com.manaBazar.entity.Orders;
import com.manaBazar.service.OrdersService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrdersController {

    private final OrdersService ordersService;

    @GetMapping("/getAllOrders")
    public ResponseEntity<ApiResponse> getAllOrders() {

        List<Orders> orders = ordersService.getAllOrders();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Orders fetched successfully", orders));
    }

    @GetMapping("/getOrdersById/{id}")
    public ResponseEntity<ApiResponse> getOrdersById(@PathVariable Long id) {

        Orders orders = ordersService.getOrdersById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Orders fetched successfully", orders));
    }

    @PostMapping("/createOrders")
    public ResponseEntity<ApiResponse> createOrders(@RequestBody OrderRequestDto orderRequest) {

        Orders createdOrder = ordersService.createOrders(orderRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Orders created successfully", createdOrder));
    }

    @PutMapping("/updateOrderStatus/{id}")
    public ResponseEntity<ApiResponse> updateOrders(@RequestBody OrderRequestDto orderRequest) {

        ordersService.updateOrdersStatus(orderRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Orders updated successfully"));
    }

    @DeleteMapping("/deleteOrders/{id}")
    public ResponseEntity<ApiResponse> deleteOrders(@PathVariable Long id) {
        ordersService.deleteOrders(id);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Orders deleted successfully"));
    }
}
