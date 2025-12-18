package com.manaBazar.service;

import com.manaBazar.entity.Address;
import java.util.List;

public interface AddressService {
    List<Address> getAllAddresses();

    Address getAddressById(Long id);

    Address createAddress(Address address);

    Address updateAddress(Long id, Address address);

    void deleteAddress(Long id);
}
