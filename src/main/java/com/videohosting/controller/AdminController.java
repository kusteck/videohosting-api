package com.videohosting.controller;

import com.videohosting.client.UserApiClient;
import com.videohosting.client.CommentApiClient;
import com.videohosting.client.VideoApiClient;
import com.videohosting.client.SubscriptionApiClient;
import com.videohosting.dto.UserDto;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserApiClient userApiClient;
    private final CommentApiClient commentApiClient;
    private final VideoApiClient videoApiClient;
    private final SubscriptionApiClient subscriptionApiClient;

    public AdminController(UserApiClient userApiClient, CommentApiClient commentApiClient, VideoApiClient videoApiClient, SubscriptionApiClient subscriptionApiClient) {
        this.userApiClient = userApiClient;
        this.commentApiClient = commentApiClient;
        this.videoApiClient = videoApiClient;
        this.subscriptionApiClient = subscriptionApiClient;
    }

    @GetMapping
    public String adminPanel(Model model) {
        model.addAttribute("users", userApiClient.getAll());
        model.addAttribute("comments", commentApiClient.getAll());
        model.addAttribute("videos", videoApiClient.getAll());
        model.addAttribute("subscriptions", subscriptionApiClient.getAll());
        return "admin-panel";
    }

    @PostMapping("/user/{id}/role")
    public String changeUserRole(@PathVariable Integer id, @RequestParam String roleName, RedirectAttributes redirectAttributes) {
        UserDto user = userApiClient.getById(id);
        if (user != null) {
            user.setRoleName(roleName);
            userApiClient.update(id, user);
            redirectAttributes.addFlashAttribute("message", "Роль изменена на " + roleName);
        }
        return "redirect:/admin";
    }

    @PostMapping("/user/{id}/delete")
    public String deleteUser(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            userApiClient.delete(id);
            redirectAttributes.addFlashAttribute("message", "Пользователь удален");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка удаления");
        }
        return "redirect:/admin";
    }

    @PostMapping("/comment/{id}/delete")
    public String deleteComment(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            commentApiClient.delete(id);
            redirectAttributes.addFlashAttribute("message", "Комментарий удален");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка удаления");
        }
        return "redirect:/admin";
    }

    @GetMapping("/subscription/{id}/delete")
    public String deleteSubscription(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            subscriptionApiClient.delete(id);
            redirectAttributes.addFlashAttribute("message", "Подписка удалена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка удаления");
        }
        return "redirect:/admin";
    }
}