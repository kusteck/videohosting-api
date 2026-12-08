package com.videohosting.controller;

import com.videohosting.client.LikeDislikeApiClient;
import com.videohosting.client.UserApiClient;
import com.videohosting.client.VideoApiClient;
import com.videohosting.dto.LikeDislikeDto;
import com.videohosting.dto.UserDto;
import com.videohosting.dto.VideoDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/likes")
public class LikeDislikeController {

    private final LikeDislikeApiClient likeDislikeApiClient;
    private final UserApiClient userApiClient;
    private final VideoApiClient videoApiClient;

    public LikeDislikeController(LikeDislikeApiClient likeDislikeApiClient, UserApiClient userApiClient, VideoApiClient videoApiClient) {
        this.likeDislikeApiClient = likeDislikeApiClient;
        this.userApiClient = userApiClient;
        this.videoApiClient = videoApiClient;
    }

    @GetMapping
    public String getAll(Model model) {
        List<LikeDislikeDto> allLikes = likeDislikeApiClient.getAll();
        List<VideoDto> videos = videoApiClient.getAll();
        
        List<Map<String, Object>> stats = new ArrayList<>();
        for (VideoDto video : videos) {
            long likes = allLikes.stream().filter(l -> l.getVideoId() != null && l.getVideoId().equals(video.getId()) && l.getLikeType() != null && l.getLikeType() == 1).count();
            long dislikes = allLikes.stream().filter(l -> l.getVideoId() != null && l.getVideoId().equals(video.getId()) && l.getLikeType() != null && l.getLikeType() == 0).count();
            
            Map<String, Object> row = new HashMap<>();
            row.put("videoId", video.getId());
            row.put("title", video.getTitle());
            row.put("likes", likes);
            row.put("dislikes", dislikes);
            stats.add(row);
        }
        
        model.addAttribute("stats", stats);
        return "likes";
    }

    @PostMapping("/video/{videoId}")
    public String setLike(@PathVariable Integer videoId,
                          @RequestParam Short likeType,
                          Principal principal) {
        
        if (principal == null) {
            return "redirect:/login";
        }

        String username = principal.getName();
        UserDto user = userApiClient.getByUsername(username);
        
        if (user != null) {
            likeDislikeApiClient.setLike(user.getId(), videoId, likeType);
        }
        
        return "redirect:/videos/view/" + videoId;
    }
}