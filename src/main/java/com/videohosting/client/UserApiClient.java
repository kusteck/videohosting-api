package com.videohosting.client;

import com.videohosting.dto.UserDto;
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
public class UserApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public UserApiClient(RestTemplate restTemplate, @Value("${api.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<UserDto> getAll() {
        try {
            UserDto[] users = restTemplate.getForObject(baseUrl + "/users", UserDto[].class);
            return users != null ? Arrays.asList(users) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }

    public UserDto getById(Integer id) {
        try {
            return restTemplate.getForObject(baseUrl + "/users/" + id, UserDto.class);
        } catch (Exception e) {
            return null;
        }
    }

    public UserDto getByUsername(String username) {
        try {
            return restTemplate.getForObject(baseUrl + "/users/username/" + username, UserDto.class);
        } catch (Exception e) {
            return null;
        }
    }

    public UserDto create(UserDto user) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> body = new HashMap<>();
            body.put("username", user.getUsername());
            body.put("email", user.getEmail());
            body.put("passwordHash", user.getPasswordHash());

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
            return restTemplate.postForObject(baseUrl + "/users", request, UserDto.class);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при создании: " + e.getMessage());
        }
    }

    public void update(Integer id, UserDto user) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> body = new HashMap<>();
            body.put("username", user.getUsername());
            body.put("email", user.getEmail());
            if (user.getPasswordHash() != null && !user.getPasswordHash().isEmpty()) {
                body.put("passwordHash", user.getPasswordHash());
            }
            body.put("roleName", user.getRoleName());

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
            restTemplate.put(baseUrl + "/users/" + id, request);
        } catch (Exception e) {
            System.out.println("Ошибка обновления: " + e.getMessage());
        }
    }

    public void delete(Integer id) {
        try {
            restTemplate.delete(baseUrl + "/users/" + id);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось удалить пользователя. Возможно, у него есть видео или комментарии.");
        }
    }
}