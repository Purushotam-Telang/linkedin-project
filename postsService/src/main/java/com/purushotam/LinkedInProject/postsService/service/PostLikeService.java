package com.purushotam.LinkedInProject.postsService.service;

import com.purushotam.LinkedInProject.postsService.entity.PostLikeEntity;
import com.purushotam.LinkedInProject.postsService.exception.BadRequestException;
import com.purushotam.LinkedInProject.postsService.exception.ResourceNotFoundException;
import com.purushotam.LinkedInProject.postsService.repository.PostLikeRepo;
import com.purushotam.LinkedInProject.postsService.repository.PostRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostLikeService {
    private final PostLikeRepo postLikeRepo;
    private final PostRepo postRepo;

    public PostLikeEntity likeThePost(Long postId) {
        if(!postRepo.findById(postId).isPresent()) {
            throw new ResourceNotFoundException("Post with id " + postId + " not found");
        }

        Long userId = 1L;
        boolean isAlreadyLiked = postLikeRepo.existsByUserIdAndPostId(userId,postId);
//        System.out.println(isAlreadyLiked+" "+postId+" "+userId);

        if(!isAlreadyLiked) {
            PostLikeEntity postLikeEntity = new PostLikeEntity();
            postLikeEntity.setPostId(postId);
            postLikeEntity.setUserId(userId);
            return postLikeRepo.save(postLikeEntity);
        }else{
            throw new BadRequestException("Post with id " + postId + " is already liked");
        }

    }
    @Transactional
    public ResponseEntity<?> unlikeThePost(Long postId) {
        postRepo.findById(postId).orElseThrow(()->new ResourceNotFoundException("Post with id " + postId + " not found"));

        Long userId = 1L;
        boolean isLiked = postLikeRepo.existsByUserIdAndPostId(userId,postId);

        if(!isLiked) {
            throw new BadRequestException("Post with id " + postId + " is already unliked");
        }else{
            postLikeRepo.deleteByUserIdAndPostId(userId,postId);
            return ResponseEntity.ok("Post with id " + postId + " is unliked");
        }
    }
}
