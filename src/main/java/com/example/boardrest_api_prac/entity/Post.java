package com.example.boardrest_api_prac.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 게시글 ID
    private String title; // 게시글 제목
    private String author; // 게시글 작성자
    private String content; // 게시글 내용

    @CreationTimestamp
    private LocalDateTime createTime; // 게시글 생성일자

    @UpdateTimestamp
    private LocalDateTime updateTime; // 게시글 수정일자

    private int viewCount; // 게시글 조회수
}
