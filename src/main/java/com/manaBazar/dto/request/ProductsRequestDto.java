package com.manaBazar.dto.request;

import lombok.Data;

@Data
public class ProductsRequestDto {

    private Integer productTypeId;

    private String productName;

    private String productDescription;

    private byte productImage;

}
