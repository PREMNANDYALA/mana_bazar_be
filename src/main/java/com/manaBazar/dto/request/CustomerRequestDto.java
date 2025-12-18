package com.manaBazar.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequestDto {

    private Long customerId;

    @NotBlank(message = "First name is required")
    private String firstName;

    private String middleName;

    private String lastName;

    @NotBlank(message = "Customer mobile number is required")
    private String customerMobileNumber;

    @Email(message = "Please enter a valid email address")
    private String customerEmail;

    private String password;

    private CustomerAddressRequestDto customerAddresses;

}
