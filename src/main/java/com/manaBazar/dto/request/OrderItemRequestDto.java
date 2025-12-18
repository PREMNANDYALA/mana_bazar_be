package com.manaBazar.dto.request;

import lombok.Data;

@Data
public class OrderItemRequestDto {

    private Long inventoryItemId;

    private Integer quantity;

}