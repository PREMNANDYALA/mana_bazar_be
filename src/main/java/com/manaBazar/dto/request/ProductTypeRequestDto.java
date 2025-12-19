package com.manaBazar.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductTypeRequestDto {

    private Integer productTypeId;

    @NotBlank(message = "Product Type Name is required")
    private String productTypeName;

}
