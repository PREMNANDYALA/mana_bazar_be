package com.manaBazar.service;

import com.manaBazar.dto.request.CustomerAddressRequestDto;
import com.manaBazar.entity.CustomerAddress;
import java.util.List;

public interface CustomerAddressService {

    List<CustomerAddress> getAllCustomerAddresses();

    CustomerAddress getCustomerAddressById(Long id);

    CustomerAddress createCustomerAddress(CustomerAddressRequestDto customerAddressRequest);

    CustomerAddress updateCustomerAddress(CustomerAddressRequestDto customerAddressRequest);

    void deleteCustomerAddress(Long id);
}
