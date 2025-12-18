package com.manaBazar.service;

import com.manaBazar.entity.Products;
import java.util.List;

public interface ProductsService {

    List<Products> getAllProducts();

    Products getProductById(Integer id);

    Products createProducts(Products products);

    Products updateProducts(Integer id, Products products);

    void deleteProducts(Integer id);
}
