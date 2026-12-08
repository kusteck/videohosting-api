package com.videohosting.client;

import com.videohosting.dto.SubscriptionDto;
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
public class SubscriptionApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public SubscriptionApiClient(RestTemplate restTemplate, @Value("${api.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<SubscriptionDto> getAll() {
        try {
            SubscriptionDto[] subs = restTemplate.getForObject(baseUrl + "/subscriptions", SubscriptionDto[].class);
            return subs != null ? Arrays.asList(subs) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }

    public SubscriptionDto create(SubscriptionDto sub) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("subscriberId", sub.getSubscriberId());
        body.put("channelId", sub.getChannelId());

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        return restTemplate.postForObject(baseUrl + "/subscriptions", request, SubscriptionDto.class);
    }

    public void delete(Integer id) {
        restTemplate.delete(baseUrl + "/subscriptions/" + id);
    }
}