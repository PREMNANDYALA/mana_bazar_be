package com.manaBazar.serviceImpl;

import com.manaBazar.entity.Products;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.ProductsRepository;
import com.manaBazar.service.ProductsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class ProductsServiceImpl implements ProductsService {

    private final ProductsRepository productsRepository;

    @Override
    public List<Products> getAllProducts() {

        log.info("Fetching all products");

        return productsRepository.findAll();
    }

    @Override
    public Products getProductById(Integer id) {

        log.info("Fetching product with id: {}", id);

        return productsRepository.findById(id).orElseThrow(() -> {
            log.warn("Product not found with id: {}", id);
            throw new EntityNotFoundException("Product not found");
        });
    }

    @Override
    public Products createProducts(Products products) {

        log.info("Creating product: {}", products);

        return productsRepository.save(products);
    }

    @Override
    public Products updateProducts(Integer id, Products products) {

        log.info("Updating product with id: {}", id);

        getProductById(id);

        products.setProductId(id);

        return productsRepository.save(products);
    }

    @Override
    public void deleteProducts(Integer id) {
        log.info("Deleting product with id: {}", id);
        productsRepository.deleteById(id);
    }
}
