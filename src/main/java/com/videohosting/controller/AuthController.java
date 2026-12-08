package com.videohosting.controller;

import com.videohosting.client.UserApiClient;
import com.videohosting.dto.UserDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UserApiClient userApiClient;

    public AuthController(UserApiClient userApiClient) {
        this.userApiClient = userApiClient;
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            Model model) {
        if (error != null) {
            model.addAttribute("error", "Неверный логин или пароль");
        }
        if (logout != null) {
            model.addAttribute("message", "Вы вышли из системы");
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           Model model) {

        System.out.println("=== РЕГИСТРАЦИЯ: " + username + " ===");

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Пароли не совпадают");
            return "register";
        }

        if (password.length() < 6) {
            model.addAttribute("error", "Пароль должен быть минимум 6 символов");
            return "register";
        }

        try {
            UserDto user = new UserDto();
            user.setUsername(username);
            user.setEmail(email);
            user.setPasswordHash(password);

            userApiClient.create(user);
            System.out.println("=== Регистрация успешна ===");
            return "redirect:/login?registered=true";

        } catch (Exception e) {
            System.out.println("=== ОШИБКА регистрации: " + e.getMessage() + " ===");
            model.addAttribute("error", "Ошибка регистрации: " + e.getMessage());
            return "register";
        }
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}