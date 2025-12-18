package com.manaBazar.dto.request;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PurchaseRequestDto {

    private Long sellerId;

    private LocalDateTime purchaseDate;

    private Double totalPrice;

    private List<PurchaseDetailsRequestDto> purchaseDetails;

}
