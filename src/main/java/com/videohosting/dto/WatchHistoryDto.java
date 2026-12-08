package com.videohosting.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WatchHistoryDto {
    private Integer id;

    @JsonProperty("userId")
    private Integer userId;

    @JsonProperty("videoId")
    private Integer videoId;

    private Integer watchDuration;
}   