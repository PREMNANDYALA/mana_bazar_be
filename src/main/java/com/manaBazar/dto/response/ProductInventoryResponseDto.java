package com.manaBazar.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductInventoryResponseDto {

    private Long inventoryId;

    private Integer productId;

    private String productName;

    private boolean available;

    private List<InventoryItemResponseDto> inventoryItems;

}
