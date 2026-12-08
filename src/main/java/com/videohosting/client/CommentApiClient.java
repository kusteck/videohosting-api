package com.videohosting.client;

import com.videohosting.dto.CommentDto;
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
public class CommentApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public CommentApiClient(RestTemplate restTemplate, @Value("${api.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<CommentDto> getAll() {
        try {
            CommentDto[] comments = restTemplate.getForObject(baseUrl + "/comments", CommentDto[].class);
            return comments != null ? Arrays.asList(comments) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }

    public CommentDto create(CommentDto comment) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("content", comment.getContent());
        body.put("userId", comment.getUserId());
        body.put("videoId", comment.getVideoId());

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        return restTemplate.postForObject(baseUrl + "/comments", request, CommentDto.class);
    }

    public void delete(Integer id) {
        restTemplate.delete(baseUrl + "/comments/" + id);
    }
}