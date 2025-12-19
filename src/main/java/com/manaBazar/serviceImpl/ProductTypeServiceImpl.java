package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.ProductTypeRequestDto;
import com.manaBazar.entity.ProductType;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.ProductTypeRepository;
import com.manaBazar.service.ProductTypeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.beans.BeanUtils;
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
    public ProductType createProductType(ProductTypeRequestDto productTypeRequest) {

        log.info("Creating product type: {}", productTypeRequest);

        ProductType productType = new ProductType();

        BeanUtils.copyProperties(productTypeRequest, productType);

        return productTypeRepository.save(productType);
    }

    @Override
    public ProductType updateProductType(ProductTypeRequestDto productTypeRequest) {

        log.info("Updating product type: {}", productTypeRequest);

        ProductType existingProductType = getProductTypeById(productTypeRequest.getProductTypeId());

        BeanUtils.copyProperties(productTypeRequest, existingProductType);

        return productTypeRepository.save(existingProductType);
    }

    @Override
    public void deleteProductType(Integer id) {

        log.info("Deleting product type by id: {}", id);

        productTypeRepository.deleteById(id);
    }
}
