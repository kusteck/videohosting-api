package com.videohosting.controller;

import com.videohosting.client.SubscriptionApiClient;
import com.videohosting.client.UserApiClient;
import com.videohosting.dto.SubscriptionDto;
import com.videohosting.dto.UserDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@Controller
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final SubscriptionApiClient subscriptionApiClient;
    private final UserApiClient userApiClient;

    public SubscriptionController(SubscriptionApiClient subscriptionApiClient, UserApiClient userApiClient) {
        this.subscriptionApiClient = subscriptionApiClient;
        this.userApiClient = userApiClient;
    }

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("subscriptions", subscriptionApiClient.getAll());
        model.addAttribute("users", userApiClient.getAll());
        return "subscriptions";
    }

    @PostMapping("/add")
    public String add(@RequestParam Integer channelId, Principal principal) {
        if (principal != null) {
            UserDto subscriber = userApiClient.getByUsername(principal.getName());
            if (subscriber != null) {
                SubscriptionDto sub = new SubscriptionDto();
                sub.setSubscriberId(subscriber.getId());
                sub.setChannelId(channelId);
                subscriptionApiClient.create(sub);
            }
        }
        return "redirect:/subscriptions";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        subscriptionApiClient.delete(id);
        return "redirect:/subscriptions";
    }
}