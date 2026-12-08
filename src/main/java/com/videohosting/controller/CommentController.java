package com.videohosting.controller;

import com.videohosting.client.CommentApiClient;
import com.videohosting.client.UserApiClient;
import com.videohosting.client.VideoApiClient;
import com.videohosting.dto.CommentDto;
import com.videohosting.dto.UserDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@Controller
@RequestMapping("/comments")
public class CommentController {

    private final CommentApiClient commentApiClient;
    private final UserApiClient userApiClient;
    private final VideoApiClient videoApiClient;

    public CommentController(CommentApiClient commentApiClient, UserApiClient userApiClient, VideoApiClient videoApiClient) {
        this.commentApiClient = commentApiClient;
        this.userApiClient = userApiClient;
        this.videoApiClient = videoApiClient;
    }

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("comments", commentApiClient.getAll());
        model.addAttribute("users", userApiClient.getAll());
        model.addAttribute("videos", videoApiClient.getAll());
        return "comments";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("comment", new CommentDto());
        model.addAttribute("videos", videoApiClient.getAll());
        return "comment-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String content,
                      @RequestParam Integer videoId,
                      Principal principal) {
        
        if (principal != null) {
            UserDto user = userApiClient.getByUsername(principal.getName());
            if (user != null) {
                CommentDto comment = new CommentDto();
                comment.setContent(content);
                comment.setUserId(user.getId());
                comment.setVideoId(videoId);
                commentApiClient.create(comment);
            }
        }
        return "redirect:/comments";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        commentApiClient.delete(id);
        return "redirect:/comments";
    }
}