package com.videohosting.client;

import com.videohosting.dto.LikeDislikeDto;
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
public class LikeDislikeApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public LikeDislikeApiClient(RestTemplate restTemplate, @Value("${api.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<LikeDislikeDto> getAll() {
        try {
            LikeDislikeDto[] likes = restTemplate.getForObject(baseUrl + "/likes", LikeDislikeDto[].class);
            return likes != null ? Arrays.asList(likes) : List.of();
        } catch (Exception e) {
            System.out.println("Ошибка получения лайков: " + e.getMessage());
            return List.of();
        }
    }

    public void setLike(Integer userId, Integer videoId, Short likeType) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("userId", userId);
        body.put("videoId", videoId);
        body.put("likeType", likeType);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        restTemplate.postForObject(baseUrl + "/likes", request, LikeDislikeDto.class);
    }
}