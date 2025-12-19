package com.manaBazar.serviceImpl;

import com.manaBazar.config.JwtService;
import com.manaBazar.dto.request.LoginRequestDto;
import com.manaBazar.dto.response.LoginResponseDto;
import com.manaBazar.entity.User;
import com.manaBazar.service.AuthenticationService;
import com.manaBazar.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;

    private final UserService userService;

    private final JwtService jwtService;

    public LoginResponseDto authenticate(LoginRequestDto loginRequest) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUserName(), loginRequest.getPassword()));

        User user = userService.getUserByMobileNumber(loginRequest.getUserName());

        String token = jwtService.generateToken(user);

        LoginResponseDto loginResponse = new LoginResponseDto();

        loginResponse.setToken(token);

        loginResponse.setName(user.getName());

        loginResponse.setUserName(user.getMobileNumber());

        loginResponse.setRole(user.getRole());

        return loginResponse;
    }

}
