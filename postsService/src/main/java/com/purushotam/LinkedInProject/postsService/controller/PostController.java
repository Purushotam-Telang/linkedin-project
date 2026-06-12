package com.purushotam.LinkedInProject.postsService.controller;

import com.purushotam.LinkedInProject.postsService.dto.PostCreationDTO;
import com.purushotam.LinkedInProject.postsService.dto.PostDTO;
import com.purushotam.LinkedInProject.postsService.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/{postId}")
    public ResponseEntity<PostDTO> getPostById(@PathVariable Long postId){
        return new ResponseEntity<>(postService.getPostById(postId), HttpStatus.FOUND);
    }

    @PostMapping("/create")
    public ResponseEntity<PostDTO> createPost(@RequestBody PostCreationDTO postCreationDTO){
        return new ResponseEntity<>(postService.createPost(postCreationDTO),HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<PostDTO>> getAllPosts(){
        return new ResponseEntity<>(postService.getAllPosts(),HttpStatus.OK);
    }
}
