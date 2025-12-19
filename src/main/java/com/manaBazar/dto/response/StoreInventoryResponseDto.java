package com.manaBazar.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StoreInventoryResponseDto {

    private Integer storeId;

    private String storeName;

    private List<ProductInventoryResponseDto> products;

}