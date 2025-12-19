package com.manaBazar.serviceImpl;

import com.manaBazar.entity.User;
import com.manaBazar.enums.Role;
import com.manaBazar.exceptions.BadRequestException;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.UserRepository;
import com.manaBazar.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Log4j2
@Service
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public User registerUser(String name, String mobileNumber, String email, String password, Role role) {

        Optional<User> user = userRepository.findByMobileNumber(mobileNumber);

        if (user.isPresent()) {
            log.error("User already exist with this mobile number : [{}]", mobileNumber);
            throw new BadRequestException("User already exist with this mobile number");
        }

        User registerNewUser = new User();

        registerNewUser.setName(name);

        registerNewUser.setMobileNumber(mobileNumber);

        registerNewUser.setEmail(email);

        registerNewUser.setPassword(passwordEncoder.encode(password));

        registerNewUser.setRole(role);

        return userRepository.save(registerNewUser);

    }

    public User getUserByMobileNumber(String mobileNumber) {

        Optional<User> user = userRepository.findByMobileNumber(mobileNumber);

        if (user.isEmpty()) {
            log.error("User not found with mobile number : [{}]", mobileNumber);
            throw new EntityNotFoundException("User Not Found");
        }
        return user.get();
    }

    @Override
    public List<User> getAllUsers() {

        return userRepository.findAll();

    }

    @Override
    public User getUserById(Long id) {

        return userRepository.findById(id).orElse(null);

    }

    @Override
    public User updateUser(Long id, User user) {

        if (userRepository.existsById(id)) {

            user.setId(id);

            if (user.getPassword() != null) {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            }
            return userRepository.save(user);
        }
        return null;
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}
