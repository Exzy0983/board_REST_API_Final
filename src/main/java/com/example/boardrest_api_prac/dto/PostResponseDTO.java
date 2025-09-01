package com.example.boardrest_api_prac.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PostResponseDTO {

    private Long id;
    private String title;
    private String author;
    private String content;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private int viewCount;
}
