package com.shopsphere.auth_service.controller;

import com.shopsphere.auth_service.dto.LoginRequest;
import com.shopsphere.auth_service.model.User;
import com.shopsphere.auth_service.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder; // NEW IMPORT
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Add PasswordEncoder

    // Inject both the repository and the encoder
    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {

        //Check1 username is already taken
        if (userRepository.existsByUsername(user.getUsername())) {
            return ResponseEntity.status(400).body("Error: Username is already taken!");
        }

        // Check2 email is already taken
        if (userRepository.existsByEmail(user.getEmail())) {
            return ResponseEntity.status(400).body("Error: Email is already registered!");
        }

        // If both checks pass, hash the password and save!
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);

        userRepository.save(user);
        return ResponseEntity.ok("Registration Successful");
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody LoginRequest loginRequest) {
        User existingUser = userRepository.findByUsername(loginRequest.getUsername());

        // USE THE ENCODER TO COMPARE PASSWORDS!
        // passwordEncoder.matches(rawPassword, hashedPasswordFromDB)
        if (existingUser != null && passwordEncoder.matches(loginRequest.getPassword(), existingUser.getPassword())) {
            return ResponseEntity.ok("Login Successful");
        } else {
            return ResponseEntity.status(401).body("Invalid user credentials");
        }
    }
}