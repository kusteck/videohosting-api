package com.videohosting.controller;

import com.videohosting.client.WatchHistoryApiClient;
import com.videohosting.client.UserApiClient;
import com.videohosting.client.VideoApiClient;
import com.videohosting.dto.UserDto;
import com.videohosting.dto.WatchHistoryDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@Controller
@RequestMapping("/watch-history")
public class WatchHistoryController {

    private final WatchHistoryApiClient watchHistoryApiClient;
    private final UserApiClient userApiClient;
    private final VideoApiClient videoApiClient;

    public WatchHistoryController(WatchHistoryApiClient watchHistoryApiClient, UserApiClient userApiClient, VideoApiClient videoApiClient) {
        this.watchHistoryApiClient = watchHistoryApiClient;
        this.userApiClient = userApiClient;
        this.videoApiClient = videoApiClient;
    }

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("watchHistories", watchHistoryApiClient.getAll());
        model.addAttribute("users", userApiClient.getAll());
        model.addAttribute("videos", videoApiClient.getAll());
        return "watch-history";
    }

    @PostMapping("/add")
    public String add(@RequestParam Integer videoId,
                      @RequestParam(required = false, defaultValue = "0") Integer watchDuration,
                      Principal principal) {
        
        if (principal != null) {
            UserDto user = userApiClient.getByUsername(principal.getName());
            if (user != null) {
                WatchHistoryDto wh = new WatchHistoryDto();
                wh.setUserId(user.getId());
                wh.setVideoId(videoId);
                wh.setWatchDuration(watchDuration);
                watchHistoryApiClient.create(wh);
            }
        }
        return "redirect:/watch-history";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        watchHistoryApiClient.delete(id);
        return "redirect:/watch-history";
    }
}