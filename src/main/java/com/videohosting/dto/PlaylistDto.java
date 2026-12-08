package com.videohosting.dto;

import lombok.Data;

@Data
public class PlaylistDto {
    private Integer id;
    private String title;
    private String description;
    private Boolean isPrivate;
    private Integer userId;
}