package com.manaBazar.controller;

import com.manaBazar.dto.request.LoginRequestDto;
import com.manaBazar.dto.response.LoginResponseDto;
import com.manaBazar.service.AuthenticationService;
import com.manaBazar.service.UserService;
import com.manaBazar.utility.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final UserService userService;

    private final AuthenticationService authenticationService;

    // @PostMapping(value = "/signUp")
    // @Operation(summary = "Sign Up", description = "To register a new user")
    // public ResponseEntity<ApiResponse> registerUser(@RequestBody RegisterUserDto
    // registerUser) {

    // userService.registerUser(registerUser.getMobileNumber(),
    // registerUser.getEmail(), registerUser.getPassword(),
    // registerUser.getRole());

    // return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "User registered in
    // successfully"));
    // }

    @PostMapping(value = "/login")
    @Operation(summary = "Login", description = "Responsible for user login")
    public ResponseEntity<ApiResponse> authenticate(@RequestBody LoginRequestDto loginRequest) {

        LoginResponseDto loginResponse = authenticationService.authenticate(loginRequest);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "User logged in successfully", loginResponse));
    }

}
