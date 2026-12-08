package com.videohosting.client;

import com.videohosting.dto.WatchHistoryDto;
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
public class WatchHistoryApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public WatchHistoryApiClient(RestTemplate restTemplate, @Value("${api.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<WatchHistoryDto> getAll() {
        try {
            WatchHistoryDto[] history = restTemplate.getForObject(baseUrl + "/watch-history", WatchHistoryDto[].class);
            return history != null ? Arrays.asList(history) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }

    public WatchHistoryDto create(WatchHistoryDto wh) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("userId", wh.getUserId());
        body.put("videoId", wh.getVideoId());
        body.put("watchDuration", wh.getWatchDuration());

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        return restTemplate.postForObject(baseUrl + "/watch-history", request, WatchHistoryDto.class);
    }

    public void delete(Integer id) {
        restTemplate.delete(baseUrl + "/watch-history/" + id);
    }
}