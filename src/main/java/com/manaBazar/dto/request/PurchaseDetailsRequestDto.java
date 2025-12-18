package com.manaBazar.dto.request;

import lombok.Data;

@Data
public class PurchaseDetailsRequestDto {

    private Integer productId;

    private Double quantity;

    private Double purchasePrice;

}
