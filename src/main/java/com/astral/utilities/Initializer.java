package com.astral.utilities;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.astral.model.UserModel;
import com.astral.model.Enums.UserRole;
import com.astral.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class Initializer {
    private final UserRepository userRepository;

    @Bean
    public ApplicationRunner initAdminUser() {
        return args -> {
            if (!userRepository.existsByRole(UserRole.ADMIN)) {
                UserModel admin = new UserModel();
                admin.setUsername("admin");
                admin.setEmail("admin@system.local");
                admin.setFullName("System Administrator");
                admin.setRole(UserRole.ADMIN);
                admin.setPassword(
                        new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("admin"));

                userRepository.save(admin);
                userRepository.flush();

                System.out.println(">>> Default admin created (username: admin, password: admin)");
            }
        };
    }
}
