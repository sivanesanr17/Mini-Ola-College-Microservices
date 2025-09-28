package com.miniolacollege.RideService.dto;

import lombok.Data;

@Data
public class User {
    private Long userId;
    private String name;
    private String email;
    private Long number;
}
