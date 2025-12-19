package com.manaBazar.service;

import com.manaBazar.dto.request.ProductTypeRequestDto;
import com.manaBazar.entity.ProductType;
import java.util.List;

public interface ProductTypeService {

    List<ProductType> getAllProductTypes();

    ProductType getProductTypeById(Integer id);

    ProductType createProductType(ProductTypeRequestDto productTypeRequest);

    ProductType updateProductType(ProductTypeRequestDto productTypeRequest);

    void deleteProductType(Integer id);

}
