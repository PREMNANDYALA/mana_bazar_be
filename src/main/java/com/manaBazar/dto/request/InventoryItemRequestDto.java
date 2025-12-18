package com.manaBazar.dto.request;

import com.manaBazar.enums.UnitType;

import lombok.Data;

@Data
public class InventoryItemRequestDto {

    private Long inventoryItemId;

    private Long inventoryId;

    private UnitType unitType;

    private Integer quantity;

    private Double price;

    private Integer minQuantity;

    private Integer maxQuantity;

    private boolean enabled;
}
