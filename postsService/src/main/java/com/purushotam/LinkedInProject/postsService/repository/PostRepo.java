package com.purushotam.LinkedInProject.postsService.repository;

import com.purushotam.LinkedInProject.postsService.entity.PostEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepo extends JpaRepository<PostEntity, Long> {
}
