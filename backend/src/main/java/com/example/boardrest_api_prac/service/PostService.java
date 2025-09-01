package com.example.boardrest_api_prac.service;

import com.example.boardrest_api_prac.dto.PostRequestDTO;
import com.example.boardrest_api_prac.dto.PostResponseDTO;
import com.example.boardrest_api_prac.entity.Post;
import com.example.boardrest_api_prac.repository.PostRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    // 게시글 생성
    public PostResponseDTO createPost(PostRequestDTO postRequestDTO) {
        Post createdPost = toEntity(postRequestDTO);
        Post savedPost = postRepository.save(createdPost);
        return toDTO(savedPost);
    }

    // 게시글 1개 조회
    public PostResponseDTO showPost(Long id) {
        Post findedPost = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("게시글을 찾을 수 없습니다"));
        return toDTO(findedPost);
    }

    // 게시글 전체 조회
    public List<PostResponseDTO> showPostAll() {
        List<Post> allPost = postRepository.findAll();
        List<PostResponseDTO> result = new ArrayList<>();
        for (Post post : allPost) {
            result.add(toDTO(post));
        }
        return result;
    }

    // 게시글 수정
    public PostResponseDTO updatePost(Long id, PostRequestDTO postRequestDTO) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("게시글을 찾을 수 없습니다"));

        post.setTitle(postRequestDTO.getTitle());
        post.setAuthor(postRequestDTO.getAuthor());
        post.setContent(postRequestDTO.getContent());

        Post updatePost = postRepository.save(post);
        return toDTO(updatePost);
    }

    // 게시글 삭제
    public void deletePost(Long id){
        postRepository.deleteById(id);
    }

    // dto -> entity
    public Post toEntity(PostRequestDTO postRequestDTO) {
        Post data = new Post();
        data.setTitle(postRequestDTO.getTitle());
        data.setAuthor(postRequestDTO.getAuthor());
        data.setContent(postRequestDTO.getContent());
        return data;
    }

    // entity -> dto
    public PostResponseDTO toDTO(Post entity) {
        PostResponseDTO data = new PostResponseDTO();
        data.setId(entity.getId());
        data.setTitle(entity.getTitle());
        data.setAuthor(entity.getAuthor());
        data.setContent(entity.getContent());
        data.setCreateTime(entity.getCreateTime());
        data.setUpdateTime(entity.getUpdateTime());
        data.setViewCount(entity.getViewCount());
        return data;
    }

}
