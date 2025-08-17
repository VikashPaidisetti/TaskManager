package com.vikash.TaskManager.repository;

import com.vikash.TaskManager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by username (used by SecurityConfig)
    Optional<User> findByUsername(String username);

    // ✅ Find user by email (used in AuthService login)
    Optional<User> findByEmail(String email);
}
