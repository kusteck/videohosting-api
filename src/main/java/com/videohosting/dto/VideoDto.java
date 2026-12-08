package com.videohosting.dto;

import lombok.Data;

@Data
public class VideoDto {
    private Integer id;
    private String title;
    private String description;
    private String videoUrl;
    private String thumbnailUrl;
    private Integer duration;
    private Long viewsCount;
    private String status;
    private Integer userId;
    private Integer categoryId;
}