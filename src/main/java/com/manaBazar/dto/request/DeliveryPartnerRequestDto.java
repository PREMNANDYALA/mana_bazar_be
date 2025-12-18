package com.manaBazar.dto.request;

import lombok.Data;

@Data
public class DeliveryPartnerRequestDto {

    private Long userId;

    private Integer deliveryPartnerId;

    private String deliveryPartnerName;

    private String deliveryPartnerMobileNumber;

    private String deliveryPartnerEmail;

    private String deliveryPartnerPassword;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String state;

    private String pinCode;

}
