package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.User;
import com.ELuD.vunavote.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // encrypt password
        return userRepo.save(user);
    }

    @Override
    public String login(String email, String password) {
        User user = userRepo.findByUsername(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        return "Login successful for " + user.getRole();
    }

    @Override
    public User loginAndReturn(String username, String password) {
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        return user;
    }

    @Override
    public void logout() {
        // For session-based auth, Spring Security handles logout
        // Here we just simulate it
        System.out.println("User logged out");
    }
}
