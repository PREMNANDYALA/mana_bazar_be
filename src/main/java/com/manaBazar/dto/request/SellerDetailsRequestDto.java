package com.manaBazar.dto.request;

import lombok.Data;

@Data
public class SellerDetailsRequestDto {

    private String sellerName;

    private String sellerMobileNumber;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String state;

    private String pinCode;

}
