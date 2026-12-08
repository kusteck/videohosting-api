package com.videohosting.client;

import com.videohosting.dto.CategoryDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;
import java.util.List;

@Component
public class CategoryApiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public CategoryApiClient(RestTemplate restTemplate, @Value("${api.base.url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public List<CategoryDto> getAll() {
        CategoryDto[] categories = restTemplate.getForObject(baseUrl + "/categories", CategoryDto[].class);
        return categories != null ? Arrays.asList(categories) : List.of();
    }

    public CategoryDto getById(Integer id) {
        return restTemplate.getForObject(baseUrl + "/categories/" + id, CategoryDto.class);
    }

    public CategoryDto create(CategoryDto category) {
        return restTemplate.postForObject(baseUrl + "/categories", category, CategoryDto.class);
    }

    public void update(Integer id, CategoryDto category) {
        restTemplate.put(baseUrl + "/categories/" + id, category);
    }

    public void delete(Integer id) {
        restTemplate.delete(baseUrl + "/categories/" + id);
    }
}