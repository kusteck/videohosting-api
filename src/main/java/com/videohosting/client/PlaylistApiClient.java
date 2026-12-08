package com.videohosting.client;

import com.videohosting.dto.PlaylistDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;
import java.util.List;

@Component
public class PlaylistApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public PlaylistApiClient(RestTemplate restTemplate, @Value("${api.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<PlaylistDto> getAll() {
        PlaylistDto[] playlists = restTemplate.getForObject(baseUrl + "/playlists", PlaylistDto[].class);
        return playlists != null ? Arrays.asList(playlists) : List.of();
    }

    public PlaylistDto getById(Integer id) {
        return restTemplate.getForObject(baseUrl + "/playlists/" + id, PlaylistDto.class);
    }

    public PlaylistDto create(PlaylistDto playlist) {
        return restTemplate.postForObject(baseUrl + "/playlists", playlist, PlaylistDto.class);
    }

    public void update(Integer id, PlaylistDto playlist) {
        restTemplate.put(baseUrl + "/playlists/" + id, playlist);
    }

    public void delete(Integer id) {
        restTemplate.delete(baseUrl + "/playlists/" + id);
    }
}