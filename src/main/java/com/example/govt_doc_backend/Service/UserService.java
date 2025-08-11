package com.example.govt_doc_backend.Service;

import com.example.govt_doc_backend.Entity.UserEntity;
import com.example.govt_doc_backend.Repo.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    @Autowired(required=true)
    private PasswordEncoder passwordEncoder;

    public UserEntity register(UserEntity user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepo.save(user);
    }
    public boolean login(String email, String rawPassword) {
        // 1. Find user by email
        UserEntity user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Compare entered password with stored hash
        if (passwordEncoder.matches(rawPassword, user.getPassword())) {
            return true; // ✅ Login success
        } else {
            return false; // ❌ Wrong password
        }
    }
}





