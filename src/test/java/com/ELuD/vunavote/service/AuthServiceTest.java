package com.ELuD.vunavote.service;

import com.ELuD.vunavote.entity.User;
import com.ELuD.vunavote.enums.Role;
import com.ELuD.vunavote.repository.UserRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepo userRepo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthServiceImpl authService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .username("student@test.com")
                .password("hashedPassword123")
                .role(Role.STUDENT)
                .build();
    }

    @Test
    void testRegisterUser() {
        User newUser = User.builder()
                .username("newuser@test.com")
                .password("plainPassword")
                .role(Role.STUDENT)
                .build();

        when(passwordEncoder.encode("plainPassword")).thenReturn("hashedPassword");
        when(userRepo.save(any(User.class))).thenReturn(newUser);

        User registered = authService.register(newUser);

        assertNotNull(registered);
        verify(passwordEncoder, times(1)).encode("plainPassword");
        verify(userRepo, times(1)).save(any(User.class));
    }

    @Test
    void testLoginSuccess() {
        when(userRepo.findByUsername("student@test.com")).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("password123", testUser.getPassword())).thenReturn(true);

        String result = authService.login("student@test.com", "password123");

        assertNotNull(result);
        assertTrue(result.contains("Login successful"));
    }

    @Test
    void testLoginWithInvalidUsername() {
        when(userRepo.findByUsername("nonexistent@test.com")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () ->
                authService.login("nonexistent@test.com", "password123")
        );
    }

    @Test
    void testLoginWithWrongPassword() {
        when(userRepo.findByUsername("student@test.com")).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("wrongPassword", testUser.getPassword())).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () ->
                authService.login("student@test.com", "wrongPassword")
        );
    }

    @Test
    void testLoginAndReturn() {
        when(userRepo.findByUsername("student@test.com")).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("password123", testUser.getPassword())).thenReturn(true);

        User result = authService.loginAndReturn("student@test.com", "password123");

        assertNotNull(result);
        assertEquals("student@test.com", result.getUsername());
        assertEquals(Role.STUDENT, result.getRole());
    }

    @Test
    void testLogout() {
        assertDoesNotThrow(() -> authService.logout());
    }
}
