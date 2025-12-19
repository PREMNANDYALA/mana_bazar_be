package com.manaBazar.service;

import com.manaBazar.dto.request.LoginRequestDto;
import com.manaBazar.dto.response.LoginResponseDto;

public interface AuthenticationService {

    LoginResponseDto authenticate(LoginRequestDto loginRequest);

}
