package com.manaBazar.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductsRequestDto {

    private Integer productId;

    @NotNull(message = "Product Type ID is required")
    private Integer productTypeId;

    @NotBlank(message = "Product Name is required")
    private String productName;

    private String productDescription;

    private byte productImage;

}
