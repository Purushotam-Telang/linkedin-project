package com.purushotam.LinkedInProject.postsService.service;

import com.purushotam.LinkedInProject.postsService.dto.PostCreationDTO;
import com.purushotam.LinkedInProject.postsService.dto.PostDTO;
import com.purushotam.LinkedInProject.postsService.entity.PostEntity;
import com.purushotam.LinkedInProject.postsService.exception.ResourceNotFoundException;
import com.purushotam.LinkedInProject.postsService.repository.PostRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepo postRepo;
    private final ModelMapper modelMapper;


    public PostDTO getPostById(Long postId) {
        PostEntity postEntity = postRepo.findById(postId).orElseThrow(
                () -> new ResourceNotFoundException("Post not found with ID "+postId)
        );
        return modelMapper.map(postEntity, PostDTO.class);
    }

    public PostDTO createPost(PostCreationDTO postCreationDTO) {
        PostEntity postEntity = modelMapper.map(postCreationDTO, PostEntity.class);
        PostEntity createdPostEntity = postRepo.save(postEntity);
        return modelMapper.map(createdPostEntity, PostDTO.class);
    }

    public List<PostDTO> getAllPosts() {
        List<PostEntity> postEntities = postRepo.findAll();
        List<PostDTO> allPosts = postEntities.stream()
                .map(post -> modelMapper.map(post, PostDTO.class))
                .toList();
        return allPosts;
    }
}
