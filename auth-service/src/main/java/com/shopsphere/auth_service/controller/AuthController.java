package com.shopsphere.auth_service.controller;

import com.shopsphere.auth_service.dto.LoginRequest;
import com.shopsphere.auth_service.model.User;
import com.shopsphere.auth_service.repository.UserRepository; // Make sure this is imported!
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    // 1. Declare the repository
    private final UserRepository userRepository;

    // 2. Inject it via constructor
    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {
        // 3. USE the repository to save the user to MySQL!
        userRepository.save(user);

        System.out.println("Saved user to database: " + user.getUsername());
        return "Registration Successful";
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest loginRequest) {
        System.out.println("Login attempt for user: " + loginRequest.getUsername());
        return "Login Successful";
    }
}