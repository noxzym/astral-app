package com.astral.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.astral.model.UserModel;
import com.astral.model.Enums.UserRole;

public interface UserRepository extends JpaRepository<UserModel, String> {
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByRole(UserRole role);

    UserModel findByUsername(String username);

    UserModel findByEmail(String email);
}
