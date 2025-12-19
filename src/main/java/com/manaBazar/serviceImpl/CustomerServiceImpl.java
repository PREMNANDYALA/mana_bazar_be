package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.CustomerRequestDto;
import com.manaBazar.entity.Customer;
import com.manaBazar.enums.Role;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.CustomerRepository;
import com.manaBazar.service.CustomerService;
import com.manaBazar.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import com.manaBazar.entity.User;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    private final UserService userService;

    @Override
    public List<Customer> getAllCustomers() {

        log.info("Fetching all customers");

        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {

        log.info("Fetching customer by id: {}", id);

        return customerRepository.findById(id).orElseThrow(() -> {

            log.error("Customer not found with id: {}", id);

            throw new EntityNotFoundException("Customer not found");
        });
    }

    @Override
    public Customer createCustomer(CustomerRequestDto customerRequest) {

        log.info("Creating customer: {}", customerRequest);

        User user = userService.registerUser(customerRequest.getCustomerName(),
                customerRequest.getCustomerMobileNumber(),
                customerRequest.getCustomerEmail(),
                customerRequest.getPassword(), Role.CUSTOMER);

        Customer customer = new Customer();

        BeanUtils.copyProperties(customerRequest, customer);

        customer.setUser(user);

        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(CustomerRequestDto customerRequest) {

        log.info("Updating customer: {}", customerRequest);

        Customer customer = getCustomerById(customerRequest.getCustomerId());

        BeanUtils.copyProperties(customerRequest, customer);

        return customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(Long id) {

        log.info("Deleting customer by id: {}", id);

        customerRepository.deleteById(id);
    }
}
