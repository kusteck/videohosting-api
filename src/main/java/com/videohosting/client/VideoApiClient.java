package com.videohosting.client;

import com.videohosting.dto.VideoDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class VideoApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public VideoApiClient(RestTemplate restTemplate, @Value("${api.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<VideoDto> getAll() {
        try {
            VideoDto[] videos = restTemplate.getForObject(baseUrl + "/videos", VideoDto[].class);
            return videos != null ? Arrays.asList(videos) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }

    public VideoDto getById(Integer id) {
        try {
            return restTemplate.getForObject(baseUrl + "/videos/" + id, VideoDto.class);
        } catch (Exception e) {
            return null;
        }
    }

    public List<VideoDto> searchByTitle(String title) {
        try {
            VideoDto[] videos = restTemplate.getForObject(baseUrl + "/videos/search?title=" + title, VideoDto[].class);
            return videos != null ? Arrays.asList(videos) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }

    public VideoDto create(VideoDto video) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> body = new HashMap<>();
            body.put("title", video.getTitle());
            body.put("description", video.getDescription());
            body.put("videoUrl", video.getVideoUrl());
            body.put("userId", video.getUserId());
            if (video.getCategoryId() != null && video.getCategoryId() > 0) {
                body.put("categoryId", video.getCategoryId());
            }

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
            return restTemplate.postForObject(baseUrl + "/videos", request, VideoDto.class);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при создании видео: " + e.getMessage());
        }
    }

    public void delete(Integer id) {
        try {
            restTemplate.delete(baseUrl + "/videos/" + id);
        } catch (Exception ignored) {
        }
    }
}