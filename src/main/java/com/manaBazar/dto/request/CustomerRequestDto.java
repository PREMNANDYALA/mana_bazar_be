package com.manaBazar.dto.request;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerRequestDto {

    private Long customerId;

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotBlank(message = "Customer mobile number is required")
    @Length(min = 10, max = 10, message = "Mobile number must be 10 digits")
    private String customerMobileNumber;

    @Email(message = "Please enter a valid email address")
    private String customerEmail;

    @NotBlank(message = "Password is required")
    private String password;

    private CustomerAddressRequestDto customerAddresses;

}
