package com.manaBazar.dto;

import lombok.Data;

@Data
public class LoginResponseDto {

    private String token;

    private String userName;

    private String role;

}

