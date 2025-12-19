package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.ProductsRequestDto;
import com.manaBazar.entity.ProductType;
import com.manaBazar.entity.Products;
import com.manaBazar.exceptions.BadRequestException;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.ProductsRepository;
import com.manaBazar.service.ProductTypeService;
import com.manaBazar.service.ProductsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class ProductsServiceImpl implements ProductsService {

    private final ProductsRepository productsRepository;

    private final ProductTypeService productTypeService;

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
    public Products createProducts(ProductsRequestDto productRequest) {

        log.info("Creating product: {}", productRequest);

        ProductType productType = productTypeService.getProductTypeById(productRequest.getProductTypeId());

        Products product = new Products();

        BeanUtils.copyProperties(productRequest, product);

        product.setProductType(productType);

        return productsRepository.save(product);
    }

    @Override
    public Products updateProducts(ProductsRequestDto productsRequest) {

        log.info("Updating product with id: {}", productsRequest.getProductId());

        if (productsRequest.getProductId() == null) {
            log.warn("Product ID is null");
            throw new BadRequestException("Product ID is required");
        }

        Products products = getProductById(productsRequest.getProductId());

        if (productsRequest.getProductTypeId() != products.getProductType().getProductTypeId()) {
            ProductType productType = productTypeService.getProductTypeById(productsRequest.getProductTypeId());
            products.setProductType(productType);
        }

        BeanUtils.copyProperties(productsRequest, products);

        return productsRepository.save(products);
    }

    @Override
    public void deleteProducts(Integer id) {

        log.info("Deleting product with id: {}", id);

        productsRepository.deleteById(id);
    }
}
