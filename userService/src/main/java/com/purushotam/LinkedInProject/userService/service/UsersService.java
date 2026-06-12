package com.purushotam.LinkedInProject.userService.service;

import com.purushotam.LinkedInProject.userService.dto.UsersDto;
import com.purushotam.LinkedInProject.userService.entity.UsersEntity;
import com.purushotam.LinkedInProject.userService.exception.BadRequestException;
import com.purushotam.LinkedInProject.userService.repository.UsersRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsersService {
    private final UsersRepo usersRepo;
    private final ModelMapper modelMapper;
    private final JWTService jwtService;
    private final PasswordHashingService passwordHashingService;

    public UsersDto signup(UsersDto user) {
        boolean isAlreadyExists = usersRepo.existsByEmail(user.getEmail());

        if(isAlreadyExists) {
            throw new BadRequestException("User already exists with Email : " + user.getEmail());
        }

        UsersEntity userToBeAdded = modelMapper.map(user, UsersEntity.class);
        userToBeAdded.setPassword(passwordHashingService.hashPassword(userToBeAdded.getPassword()));

        return modelMapper.map(usersRepo.save(userToBeAdded),UsersDto.class);

    }

    public String login(UsersDto user) {
        boolean isAlreadyExists = usersRepo.existsByEmail(user.getEmail());

        if(!isAlreadyExists) {
            throw new BadRequestException("Incorrect email or password");
        }
        UsersEntity storedUser = usersRepo.findByEmail(user.getEmail());
        if(!passwordHashingService.matchPassword(user.getPassword(), storedUser.getPassword())) {
            throw new BadRequestException("Incorrect email or password");
        }
        return jwtService.getToken(storedUser);

    }
}
