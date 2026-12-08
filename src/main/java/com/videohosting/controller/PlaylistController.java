package com.videohosting.controller;

import com.videohosting.client.PlaylistApiClient;
import com.videohosting.client.UserApiClient;
import com.videohosting.dto.PlaylistDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/playlists")
public class PlaylistController {

    private final PlaylistApiClient playlistApiClient;
    private final UserApiClient userApiClient;

    public PlaylistController(PlaylistApiClient playlistApiClient, UserApiClient userApiClient) {
        this.playlistApiClient = playlistApiClient;
        this.userApiClient = userApiClient;
    }

    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("playlists", playlistApiClient.getAll());
        model.addAttribute("users", userApiClient.getAll());
        return "playlists";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("playlist", new PlaylistDto());
        model.addAttribute("users", userApiClient.getAll());
        return "playlist-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute PlaylistDto playlist) {
        playlistApiClient.create(playlist);
        return "redirect:/playlists";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        model.addAttribute("playlist", playlistApiClient.getById(id));
        model.addAttribute("users", userApiClient.getAll());
        return "playlist-form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id, @ModelAttribute PlaylistDto playlist) {
        playlistApiClient.update(id, playlist);
        return "redirect:/playlists";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        playlistApiClient.delete(id);
        return "redirect:/playlists";
    }
}