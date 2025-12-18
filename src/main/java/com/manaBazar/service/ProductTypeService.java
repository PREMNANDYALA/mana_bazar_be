package com.manaBazar.service;

import com.manaBazar.entity.ProductType;
import java.util.List;

public interface ProductTypeService {

    List<ProductType> getAllProductTypes();

    ProductType getProductTypeById(Integer id);

    ProductType createProductType(ProductType productType);

    ProductType updateProductType(Integer id, ProductType productType);

    void deleteProductType(Integer id);

}
