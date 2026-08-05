package com.restaurant.backend.user.repository;

import com.restaurant.backend.user.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    // Check whether an email already exists during registration
    boolean existsByEmail(String email);

    // Check whether a username already exists during registration
    boolean existsByUsername(String username);

    // Find user account by email for authentication process
    Optional<UserAccount> findByEmail(String email);

    // Find user account by username
    Optional<UserAccount> findByUsername(String username);
}
