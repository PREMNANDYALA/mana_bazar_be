package com.manaBazar.dto.request;

import java.util.List;

import com.manaBazar.enums.Status;
import lombok.Data;

@Data
public class OrderRequestDto {

    private Long orderId;

    private Long customerId;

    private Long customerAddressId;

    private List<OrderItemRequestDto> orderItems;

    private double totalAmount;

    private Status orderStatus;
}