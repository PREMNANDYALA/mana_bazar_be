package com.manaBazar.dto.response;

import com.manaBazar.enums.Role;

import lombok.Data;

@Data
public class LoginResponseDto {

    private String name;

    private String token;

    private String userName;

    private Role role;

}
