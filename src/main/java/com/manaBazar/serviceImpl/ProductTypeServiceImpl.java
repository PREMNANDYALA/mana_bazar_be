package com.manaBazar.serviceImpl;

import com.manaBazar.entity.ProductType;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.ProductTypeRepository;
import com.manaBazar.service.ProductTypeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class ProductTypeServiceImpl implements ProductTypeService {

    private final ProductTypeRepository productTypeRepository;

    @Override
    public List<ProductType> getAllProductTypes() {

        log.info("Fetching all product types");

        return productTypeRepository.findAll();
    }

    @Override
    public ProductType getProductTypeById(Integer id) {

        log.info("Fetching product type by id: {}", id);

        return productTypeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product type not found"));
    }

    @Override
    public ProductType createProductType(ProductType productType) {

        log.info("Creating product type: {}", productType);

        return productTypeRepository.save(productType);
    }

    @Override
    public ProductType updateProductType(Integer id, ProductType productType) {

        log.info("Updating product type: {}", productType);

        getProductTypeById(id);

        productType.setProductTypeId(id);

        return productTypeRepository.save(productType);
    }

    @Override
    public void deleteProductType(Integer id) {

        log.info("Deleting product type by id: {}", id);

        productTypeRepository.deleteById(id);
    }
}
