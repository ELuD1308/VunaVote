package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.Staff;
import com.ELuD.vunavote.entity.User;
import com.ELuD.vunavote.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/staff/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {
        return authService.login(username, password);
    }

    @PostMapping("/logout")
    public String logout() {
        authService.logout();
        return "Logged out successfully";
    }
}
