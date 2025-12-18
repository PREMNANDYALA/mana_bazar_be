package com.manaBazar.controller;

import com.manaBazar.entity.User;
import com.manaBazar.service.UserService;
import com.manaBazar.utility.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/getAllUsers")
    public ResponseEntity<ApiResponse> getAllUsers() {

        List<User> users = userService.getAllUsers();

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "Users fetched successfully", users));
    }

    @GetMapping("/getUserById/{id}")
    public ResponseEntity<ApiResponse> getUserById(@PathVariable Long id) {

        User user = userService.getUserById(id);

        return ResponseEntity.ok(new ApiResponse(200, "SUCCESS", "User fetched successfully", user));
    }

}
