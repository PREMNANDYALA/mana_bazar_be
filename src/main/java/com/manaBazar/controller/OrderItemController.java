package com.manaBazar.controller;

import com.manaBazar.entity.OrderItem;
import com.manaBazar.service.OrderItemService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order-item")
@RequiredArgsConstructor
public class OrderItemController {

    private final OrderItemService orderItemService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllOrderItems() {
        List<OrderItem> orderItems = orderItemService.getAllOrderItems();
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Order items fetched successfully", orderItems));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getOrderItemById(@PathVariable Long id) {
        OrderItem orderItem = orderItemService.getOrderItemById(id);
        if (orderItem != null) {
            return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Order item fetched successfully", orderItem));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Order item not found"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createOrderItem(@RequestBody OrderItem orderItem) {
        OrderItem createdOrderItem = orderItemService.createOrderItem(orderItem);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Order item created successfully", createdOrderItem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateOrderItem(@PathVariable Long id, @RequestBody OrderItem orderItem) {
        OrderItem updatedOrderItem = orderItemService.updateOrderItem(id, orderItem);
        if (updatedOrderItem != null) {
            return ResponseEntity
                    .ok(new ApiResponse(200, "SUCCESS", "Order item updated successfully", updatedOrderItem));
        }
        return ResponseEntity.status(404).body(new ApiResponse(404, "NOT_FOUND", "Order item not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteOrderItem(@PathVariable Long id) {
        orderItemService.deleteOrderItem(id);
        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Order item deleted successfully"));
    }
}
