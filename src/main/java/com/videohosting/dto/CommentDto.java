package com.videohosting.dto;

import lombok.Data;

@Data
public class CommentDto {
    private Integer id;
    private String content;
    private Integer userId;
    private Integer videoId;
    private Integer parentId;
    private String username;
}