package com.manaBazar.dto.response;

import com.manaBazar.enums.UnitType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryItemResponseDto {

    private Long inventoryItemId;

    private UnitType unitType;

    private Integer quantity;

    private Double price;

    private Integer minQuantity;

    private Integer maxQuantity;

    private boolean enabled;

}
