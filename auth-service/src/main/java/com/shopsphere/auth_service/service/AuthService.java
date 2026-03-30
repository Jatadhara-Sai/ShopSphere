package com.shopsphere.auth_service.service;

import com.shopsphere.auth_service.dto.LoginRequest;
import com.shopsphere.auth_service.exception.InvalidCredentialsException;
import com.shopsphere.auth_service.exception.UserAlreadyExistsException;
import com.shopsphere.auth_service.exception.InvalidEmailFormatException ;
import com.shopsphere.auth_service.model.User;
import com.shopsphere.auth_service.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service // Tells Spring this is where the business rules live
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(User user) {

        // 1. Verify the email format using Regex
        // This regex ensures it has text, an '@' symbol, a domain, and a valid extension (like .com)
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (user.getEmail() == null || !user.getEmail().matches(emailRegex)) {
            throw new InvalidEmailFormatException("Error: Please provide a valid email address!");
        }

        // 2. Check rules for duplicates
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new UserAlreadyExistsException("Error: Username is already taken!");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new UserAlreadyExistsException("Error: Email is already registered!");
        }

        // 3. Hash password and save
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    public void loginUser(LoginRequest loginRequest) {
        User existingUser = userRepository.findByUsername(loginRequest.getUsername());

        // Check credentials and throw exception if they are wrong
        if (existingUser == null || !passwordEncoder.matches(loginRequest.getPassword(), existingUser.getPassword())) {
            throw new InvalidCredentialsException("Invalid user credentials");
        }
    }
}