package com.purushotam.LinkedInProject.postsService.controller;

import com.purushotam.LinkedInProject.postsService.entity.PostLikeEntity;
import com.purushotam.LinkedInProject.postsService.service.PostLikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PostLikeController {
    private final PostLikeService postLikeService;

    @GetMapping("/{postId}/like")
    public ResponseEntity<PostLikeEntity> postLike(@PathVariable Long postId) {
        return new ResponseEntity<>(postLikeService.likeThePost(postId), HttpStatus.OK);
    }
    @GetMapping("/{postId}/unlike")
    public ResponseEntity<?> postUnike(@PathVariable Long postId) {
        return ResponseEntity.ok(postLikeService.unlikeThePost(postId));
    }
}
