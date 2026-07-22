package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.User;
import com.ELuD.vunavote.enums.Role;
import com.ELuD.vunavote.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    private MockMvc mockMvc;

    @Mock
    private AuthService authService;

    @Mock
    private Model model;

    @InjectMocks
    private AuthController authController;

    private User testStudent;
    private User testStaff;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(authController).build();

        testStudent = User.builder()
                .id(1L)
                .username("student@test.com")
                .role(Role.STUDENT)
                .build();

        testStaff = User.builder()
                .id(2L)
                .username("staff@test.com")
                .role(Role.STAFF)
                .build();
    }

    @Test
    void testShowRegisterPage() {
        String result = authController.showRegisterPage(model);
        assert result.equals("register");
        verify(model, times(1)).addAttribute(eq("user"), any());
    }

    @Test
    void testRegisterUserSuccess() {
        when(authService.register(any(User.class))).thenReturn(testStudent);

        String result = authController.register(testStudent, model);

        assert result.equals("login");
        verify(authService, times(1)).register(any(User.class));
    }

    @Test
    void testShowLoginPage() {
        String result = authController.showLoginPage();
        assert result.equals("login");
    }

    @Test
    void testLoginAsStudentSuccess() {
        when(authService.loginAndReturn("student@test.com", "password123")).thenReturn(testStudent);

        String result = authController.login("student@test.com", "password123", model);

        assert result.equals("redirect:/student/dashboard");
    }

    @Test
    void testLoginAsStaffSuccess() {
        when(authService.loginAndReturn("staff@test.com", "password123")).thenReturn(testStaff);

        String result = authController.login("staff@test.com", "password123", model);

        assert result.equals("redirect:/staff/dashboard/2");
    }

    @Test
    void testLoginWithInvalidCredentials() {
        when(authService.loginAndReturn("invalid@test.com", "wrongpassword"))
                .thenThrow(new IllegalArgumentException("Invalid credentials"));

        String result = authController.login("invalid@test.com", "wrongpassword", model);

        assert result.equals("login");
        verify(model, times(1)).addAttribute(eq("errorMessage"), any());
    }

    @Test
    void testLogout() {
        String result = authController.logout();

        assert result.equals("redirect:/auth/login");
        verify(authService, times(1)).logout();
    }
}
