package com.purushotam.LinkedInProject.postsService.repository;

import com.purushotam.LinkedInProject.postsService.entity.PostLikeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface PostLikeRepo extends JpaRepository<PostLikeEntity, Long> {

    boolean existsByUserIdAndPostId(Long userId, Long postId);

    void deleteByUserIdAndPostId(Long userId, Long postId);
}
