//package com.ELuD.vunavote.controller;
//
//import com.ELuD.vunavote.entity.User;
//import com.ELuD.vunavote.service.AuthService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/auth")
//
//public class AuthController {
//
//    private AuthService authService;
//
//    public AuthController(AuthService authService) {
//        this.authService = authService;
//    }
//
//    @PostMapping("/register")
//    public User register(@RequestBody User user) {
//        return authService.register(user);
//    }
//
//    @GetMapping("/register")
//    public String showRegisterPage(Model model) {
//        model.addAttribute("user", new User());
//        return "register";
//    }
//
//
//    @PostMapping("/login")
//    public String login(@RequestParam String username,
//                        @RequestParam String password) {
//        return authService.login(username, password);
//    }
//
//    @PostMapping("/logout")
//    public String logout() {
//        authService.logout();
//        return "Logged out successfully";
//    }
//}


package com.ELuD.vunavote.controller;

import com.ELuD.vunavote.entity.User;
import com.ELuD.vunavote.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Registration form (GET)
    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register"; // renders register.html
    }

    // Registration submission (POST)
    @PostMapping("/register")
    public String register(@ModelAttribute("user") User user, Model model) {
        authService.register(user);
        model.addAttribute("successMessage", "Registration successful! You can now log in.");
        return "login"; // redirect to login.html after registration
    }

    // Login form (GET)
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // renders login.html
    }

    // Login submission (POST)
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {
        try {
            User user = authService.loginAndReturn(username, password);
            if (user.getRole().toString().equals("STAFF")) {
                return "redirect:/staff/dashboard/" + user.getId();
            } else {
                return "redirect:/student/dashboard";
            }
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "login";
        }
    }

    @PostMapping("/logout")
    public String logout() {
        authService.logout();
        return "redirect:/auth/login";
    }
}
