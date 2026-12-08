package com.videohosting.controller;

import com.videohosting.client.UserApiClient;
import com.videohosting.dto.UserDto;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserApiClient userApiClient;

    public UserController(UserApiClient userApiClient) {
        this.userApiClient = userApiClient;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'ADMIN')")
    public String getAllUsers(Model model) {
        model.addAttribute("users", userApiClient.getAll());
        return "users";
    }

    @GetMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String showAddForm(Model model) {
        model.addAttribute("user", new UserDto());
        return "user-form";
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addUser(@ModelAttribute UserDto user) {
        userApiClient.create(user);
        return "redirect:/users";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String showEditForm(@PathVariable Integer id, Model model) {
        model.addAttribute("user", userApiClient.getById(id));
        return "user-form";
    }

    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String updateUser(@PathVariable Integer id, @ModelAttribute UserDto user) {
        userApiClient.update(id, user);
        return "redirect:/users";
    }

    // МЕТОД ДЛЯ УДАЛЕНИЯ ПОЛЬЗОВАТЕЛЯ
    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteUser(@PathVariable Integer id) {
        userApiClient.delete(id);
        return "redirect:/users";
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('USER', 'MODERATOR', 'ADMIN')")
    public String searchUsers(@RequestParam(required = false) String username, Model model) {
        List<UserDto> results;
        if (username != null && !username.isEmpty()) {
            UserDto user = userApiClient.getByUsername(username);
            results = user != null ? List.of(user) : List.of();
        } else {
            results = userApiClient.getAll();
        }
        model.addAttribute("users", results);
        model.addAttribute("searchUsername", username);
        return "users";
    }
}