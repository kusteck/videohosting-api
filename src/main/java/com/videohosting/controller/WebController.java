package com.videohosting.controller;

import com.videohosting.client.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    private final UserApiClient userApiClient;
    private final VideoApiClient videoApiClient;
    private final CategoryApiClient categoryApiClient;
    private final CommentApiClient commentApiClient;
    private final PlaylistApiClient playlistApiClient;
    private final SubscriptionApiClient subscriptionApiClient;
    private final LikeDislikeApiClient likeDislikeApiClient;
    private final WatchHistoryApiClient watchHistoryApiClient;

    public WebController(UserApiClient userApiClient,
                         VideoApiClient videoApiClient,
                         CategoryApiClient categoryApiClient,
                         CommentApiClient commentApiClient,
                         PlaylistApiClient playlistApiClient,
                         SubscriptionApiClient subscriptionApiClient,
                         LikeDislikeApiClient likeDislikeApiClient,
                         WatchHistoryApiClient watchHistoryApiClient) {
        this.userApiClient = userApiClient;
        this.videoApiClient = videoApiClient;
        this.categoryApiClient = categoryApiClient;
        this.commentApiClient = commentApiClient;
        this.playlistApiClient = playlistApiClient;
        this.subscriptionApiClient = subscriptionApiClient;
        this.likeDislikeApiClient = likeDislikeApiClient;
        this.watchHistoryApiClient = watchHistoryApiClient;
    }

    @GetMapping("/")
    public String home(Model model) {
        try {
            model.addAttribute("videos", videoApiClient.getAll());
            model.addAttribute("categories", categoryApiClient.getAll());
            model.addAttribute("totalUsers", userApiClient.getAll().size());
            model.addAttribute("totalVideos", videoApiClient.getAll().size());
        } catch (Exception ignored) {
        }
        return "index";
    }
}