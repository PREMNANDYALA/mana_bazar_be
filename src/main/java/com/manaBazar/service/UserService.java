package com.manaBazar.service;

import java.util.List;

import com.manaBazar.entity.User;
import com.manaBazar.enums.Role;

public interface UserService {

    User registerUser(String name, String mobileNumber, String email, String password, Role role);

    User getUserByMobileNumber(String mobileNumber);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

}
