package com.manaBazar.service;

import com.manaBazar.entity.Customer;
import com.manaBazar.dto.request.CustomerRequestDto;
import java.util.List;

public interface CustomerService {

    List<Customer> getAllCustomers();

    Customer getCustomerById(Long id);

    Customer createCustomer(CustomerRequestDto customerRequest);

    Customer updateCustomer(CustomerRequestDto customerRequest);

    void deleteCustomer(Long id);
}
