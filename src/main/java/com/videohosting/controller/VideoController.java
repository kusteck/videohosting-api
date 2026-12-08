package com.videohosting.controller;

import com.videohosting.client.VideoApiClient;
import com.videohosting.client.UserApiClient;
import com.videohosting.client.CategoryApiClient;
import com.videohosting.client.LikeDislikeApiClient;
import com.videohosting.client.CommentApiClient;
import com.videohosting.dto.UserDto;
import com.videohosting.dto.VideoDto;
import com.videohosting.dto.LikeDislikeDto;
import com.videohosting.dto.CommentDto;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/videos")
public class VideoController {

    private final VideoApiClient videoApiClient;
    private final UserApiClient userApiClient;
    private final CategoryApiClient categoryApiClient;
    private final LikeDislikeApiClient likeDislikeApiClient;
    private final CommentApiClient commentApiClient;

    public VideoController(VideoApiClient videoApiClient, UserApiClient userApiClient, CategoryApiClient categoryApiClient, LikeDislikeApiClient likeDislikeApiClient, CommentApiClient commentApiClient) {
        this.videoApiClient = videoApiClient;
        this.userApiClient = userApiClient;
        this.categoryApiClient = categoryApiClient;
        this.likeDislikeApiClient = likeDislikeApiClient;
        this.commentApiClient = commentApiClient;
    }

    @GetMapping
    public String getAllVideos(Model model) {
        model.addAttribute("videos", videoApiClient.getAll());
        model.addAttribute("users", userApiClient.getAll());
        model.addAttribute("categories", categoryApiClient.getAll());
        return "videos";
    }

    @GetMapping("/view/{id}")
    public String viewVideo(@PathVariable Integer id, Model model) {
        VideoDto video = videoApiClient.getById(id);
        model.addAttribute("video", video);
        
        if (video != null) {
            List<LikeDislikeDto> allLikes = likeDislikeApiClient.getAll();
            long likesCount = allLikes.stream().filter(l -> l.getVideoId() != null && l.getVideoId().equals(id) && l.getLikeType() != null && l.getLikeType() == 1).count();
            long dislikesCount = allLikes.stream().filter(l -> l.getVideoId() != null && l.getVideoId().equals(id) && l.getLikeType() != null && l.getLikeType() == 0).count();
            model.addAttribute("likesCount", likesCount);
            model.addAttribute("dislikesCount", dislikesCount);
            
            List<CommentDto> videoComments = commentApiClient.getAll().stream()
                .filter(c -> c.getVideoId() != null && c.getVideoId().equals(id))
                .collect(Collectors.toList());
            model.addAttribute("comments", videoComments);
            model.addAttribute("users", userApiClient.getAll());
        }
        return "video-view";
    }

    @GetMapping("/add")
    public String showAddForm(Model model, Principal principal) {
        model.addAttribute("video", new VideoDto());
        model.addAttribute("categories", categoryApiClient.getAll());
        
        if (principal != null) {
            UserDto currentUser = userApiClient.getByUsername(principal.getName());
            model.addAttribute("currentUser", currentUser);
        }
        return "video-form";
    }

    @PostMapping("/add")
    public String addVideo(@RequestParam String title,
                           @RequestParam(required = false) String description,
                           @RequestParam String videoUrl,
                           @RequestParam(required = false) Integer categoryId,
                           Principal principal) {
        VideoDto video = new VideoDto();
        video.setTitle(title);
        video.setDescription(description);
        video.setVideoUrl(videoUrl);
        video.setCategoryId(categoryId);
        
        if (principal != null) {
            UserDto currentUser = userApiClient.getByUsername(principal.getName());
            if (currentUser != null) video.setUserId(currentUser.getId());
        }
        
        videoApiClient.create(video);
        return "redirect:/videos";
    }

    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteVideo(@PathVariable Integer id) {
        videoApiClient.delete(id);
        return "redirect:/videos";
    }

    @GetMapping("/search")
    public String searchVideos(@RequestParam(required = false) String title, Model model) {
        List<VideoDto> results;
        if (title != null && !title.isEmpty()) {
            results = videoApiClient.searchByTitle(title);
        } else {
            results = videoApiClient.getAll();
        }
        model.addAttribute("videos", results);
        model.addAttribute("users", userApiClient.getAll());
        model.addAttribute("categories", categoryApiClient.getAll());
        return "videos";
    }
}