package com.manaBazar.service;

import com.manaBazar.dto.request.ProductsRequestDto;
import com.manaBazar.entity.Products;
import java.util.List;

public interface ProductsService {

    List<Products> getAllProducts();

    Products getProductById(Integer id);

    Products createProducts(ProductsRequestDto productsRequest);

    Products updateProducts(ProductsRequestDto productsRequest);

    void deleteProducts(Integer id);
}
