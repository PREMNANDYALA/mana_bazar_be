package com.manaBazar.service;

import com.manaBazar.dto.LoginResponseDto;
import com.manaBazar.dto.request.LoginRequestDto;

public interface AuthenticationService {

    LoginResponseDto authenticate(LoginRequestDto loginRequest);

}
