package com.shopsphere.auth_service.repository;

import com.shopsphere.auth_service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username); // Used for login

    // Check if a username,email already exists in the database or not
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}