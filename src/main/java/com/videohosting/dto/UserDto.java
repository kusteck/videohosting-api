package com.videohosting.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDto {
    private Integer id;
    private String username;
    private String email;
    private String passwordHash;
    private Boolean isActive;
    private String roleName;
}