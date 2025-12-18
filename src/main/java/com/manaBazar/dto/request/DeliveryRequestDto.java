package com.manaBazar.dto.request;

import com.manaBazar.enums.Status;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DeliveryRequestDto {

    @NotBlank(message = "Delivery ID is required")
    private Long deliveryId;

    private Long orderId;

    private Integer deliveryPartnerId;

    private Long customerAddressId;

    private Status deliveryStatus;

}
