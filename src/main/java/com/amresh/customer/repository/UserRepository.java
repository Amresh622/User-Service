package com.amresh.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.amresh.customer.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by email (used for login)
    Optional<User> findByEmail(String email);

    // Check if email already exists (used for registration validation)
    boolean existsByEmail(String email);
}
