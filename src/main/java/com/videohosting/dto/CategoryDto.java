package com.videohosting.dto;

import lombok.Data;

@Data
public class CategoryDto {
    private Integer id;
    private String name;
    private String slug;
    private String description;
}