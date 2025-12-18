package com.manaBazar.dto.request;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InventoryRequestDto {

    private Long inventoryId;

    @NotBlank(message = "Store ID is required")
    private Integer storeId;

    @NotBlank(message = "Product ID is required")
    private Integer productId;

    @NotBlank(message = "Availability is required")
    private boolean isAvailable;

    @NotBlank(message = "Inventory items are required")
    private List<InventoryItemRequestDto> inventoryItems;

}
