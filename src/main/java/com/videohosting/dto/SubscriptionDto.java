package com.videohosting.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SubscriptionDto {
    private Integer id;
    private Integer subscriberId;
    private Integer channelId;
}