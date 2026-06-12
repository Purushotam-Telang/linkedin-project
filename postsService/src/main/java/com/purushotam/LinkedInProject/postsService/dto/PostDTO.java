package com.purushotam.LinkedInProject.postsService.dto;

import lombok.Data;


import java.time.LocalDateTime;

@Data
public class PostDTO {
    private Long id;

    private String content;

    private LocalDateTime createdDate;
}
