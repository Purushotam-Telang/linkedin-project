package com.purushotam.LinkedInProject.userService.repository;

import com.purushotam.LinkedInProject.userService.dto.UsersDto;
import com.purushotam.LinkedInProject.userService.entity.UsersEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepo extends JpaRepository<UsersEntity,Long> {
    boolean existsByEmail(String email);

    UsersEntity findByEmail(String email);
}
