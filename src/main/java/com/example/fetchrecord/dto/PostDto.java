package com.example.fetchrecord.dto;

import lombok.Data;

@Data
public class PostDto {

    private Long userId;
    private Long id;
    private String title;
    private String body;
    private int reactions;
}
