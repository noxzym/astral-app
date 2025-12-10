package com.astral.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.astral.model.UserModel;
import com.astral.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserModel register(UserModel user) {
        if (isUserDataIncomplete(user)) {
            throw new RuntimeException("Semua data wajib dilengkapi.");
        }

        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username sudah digunakan.");
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email sudah digunakan.");
        }

        // Hash password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    public UserModel authenticate(String usernameEmail, String rawPassword) {
        UserModel user = userRepository.findByUsername(usernameEmail);

        if (user == null) {
            user = userRepository.findByEmail(usernameEmail);

            if (user == null) {
                throw new RuntimeException("User tidak ditemukan.");
            }
        }

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new RuntimeException("Username atau Password salah.");
        }

        return user;
    }

    public UserModel updateProfile(String username, UserModel newData) {
        UserModel user = userRepository.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("User tidak ditemukan");
        }

        // Update data yang boleh diganti
        user.setEmail(newData.getEmail());
        user.setFullName(newData.getFullName());

        return userRepository.save(user);
    }

    public boolean updatePassword(String username, String oldPassword, String newPassword) {
        UserModel user = userRepository.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("User tidak ditemukan");
        }

        // Cocokkan password lama
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return false; // old password salah
        }

        // Simpan password baru
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        return true;
    }

    public UserModel getUser(String username) {
        return userRepository.findByUsername(username);
    }

    public void deleteUser(String username) {
        UserModel user = userRepository.findByUsername(username);
        if (user != null) {
            userRepository.delete(user);
        }
    }

    private boolean isUserDataIncomplete(UserModel user) {
        if (user == null)
            return true;

        return isEmpty(user.getUsername()) ||
                isEmpty(user.getEmail()) ||
                isEmpty(user.getPassword());
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
