package com.example.boardrest_api_prac.controller;

import com.example.boardrest_api_prac.dto.PostRequestDTO;
import com.example.boardrest_api_prac.dto.PostResponseDTO;
import com.example.boardrest_api_prac.service.PostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/posts")
@Tag(name = "게시판", description = "게시글 관리 API")
@SecurityRequirement(name = "bearerAuth")
public class PostController {
    private final PostService postService;

    // 게시글 생성
    @PostMapping
    @Operation(summary = "게시글 생성", description = "새로운 게시글을 생성합니다")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "게시글 생성 성공"),
            @ApiResponse(responseCode = "500", description = "서버 오류"),
    })
    public ResponseEntity<PostResponseDTO> createPost(@RequestBody PostRequestDTO postRequestDTO) {
        PostResponseDTO createdPost = postService.createPost(postRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPost);
    }

    // 게시글 1개 조회
    @GetMapping("/{id}")
    @Operation(summary = "게시글 단일 조회", description = "게시글을 1개만 조회합니다")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "조회 성공"),
            @ApiResponse(responseCode = "500", description = "서버 오류"),
    })
    public ResponseEntity<PostResponseDTO> showPost(@PathVariable Long id) {
        PostResponseDTO foundPost = postService.showPost(id);
        return ResponseEntity.status(HttpStatus.OK).body(foundPost);
    }

    // 게시글 전체 조회
    @GetMapping
    @Operation(summary = "게시글 전체 조회", description = "모든 게시글을 조회합니다")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "조회 성공"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<List<PostResponseDTO>> showPostAll() {
        List<PostResponseDTO> foundPost = postService.showPostAll();
        return ResponseEntity.status(HttpStatus.OK).body(foundPost);
    }

    // 게시글 수정
    @PutMapping("/{id}")
    @Operation(summary = "게시글 수정", description = "게시글을 수정합니다")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "수정 성공"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<PostResponseDTO> updatePost(@PathVariable Long id, @RequestBody PostRequestDTO postRequestDTO) {
        PostResponseDTO updatePost = postService.updatePost(id, postRequestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(updatePost);
    }

    // 게시글 삭제
    @DeleteMapping("/{id}")
    @Operation(summary = "게시글 삭제", description = "게시글을 삭제합니다")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "삭제 성공"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
