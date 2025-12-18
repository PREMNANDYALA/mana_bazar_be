package com.manaBazar.dto.request;

import com.manaBazar.enums.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegisterUserDto {

    @NotBlank(message = "First name is mandatory")
    private String firstName;

    @NotBlank(message = "Last name is mandatory")
    private String lastName;

    @NotBlank(message = "Middle name is mandatory")
    private String middleName;

    @Email(message = "Please enter a valid email address")
    private String email;

    @NotBlank(message = "Mobile number is mandatory")
    @Pattern(regexp = "\\d{10}", message = "Mobile number must be 10 digits long")
    private String mobileNumber;

    @NotBlank(message = "Password is mandatory")
    private String password;

    private Role role;

}
