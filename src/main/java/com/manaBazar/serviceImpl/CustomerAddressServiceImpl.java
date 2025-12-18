package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.CustomerAddressRequestDto;
import com.manaBazar.entity.CustomerAddress;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.CustomerAddressRepository;
import com.manaBazar.service.CustomerAddressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class CustomerAddressServiceImpl implements CustomerAddressService {

    private final CustomerAddressRepository customerAddressRepository;

    @Override
    public List<CustomerAddress> getAllCustomerAddresses() {

        log.info("Fetching all customer addresses");

        return customerAddressRepository.findAll();
    }

    @Override
    public CustomerAddress getCustomerAddressById(Long id) {

        log.info("Fetching customer address by id: {}", id);

        return customerAddressRepository.findById(id).orElseThrow(() -> {
            log.error("Customer address not found with id: {}", id);
            return new EntityNotFoundException("Customer address not found");
        });
    }

    @Override
    public CustomerAddress createCustomerAddress(CustomerAddressRequestDto customerAddressRequest) {

        log.info("Creating customer address");

        CustomerAddress customerAddress = new CustomerAddress();

        BeanUtils.copyProperties(customerAddressRequest, customerAddress);

        return customerAddressRepository.save(customerAddress);
    }

    @Override
    public CustomerAddress updateCustomerAddress(CustomerAddressRequestDto customerAddressRequest) {

        log.info("Updating customer address by id: {}", customerAddressRequest.getCustomerAddressId());

        CustomerAddress existingCustomerAddress = getCustomerAddressById(customerAddressRequest.getCustomerAddressId());

        BeanUtils.copyProperties(customerAddressRequest, existingCustomerAddress);

        return customerAddressRepository.save(existingCustomerAddress);
    }

    @Override
    public void deleteCustomerAddress(Long id) {

        log.info("Deleting customer address by id: {}", id);

        getCustomerAddressById(id);

        customerAddressRepository.deleteById(id);
    }

}
