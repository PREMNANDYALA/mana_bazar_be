package com.manaBazar.dto.request;

import lombok.Data;

@Data
public class StoresRequestDto {

    private String storeName;

    private String storeContactNumber;

    private String addressLine1;

    private String addressLine2;

    private String city;

    private String state;

    private String pinCode;

}
