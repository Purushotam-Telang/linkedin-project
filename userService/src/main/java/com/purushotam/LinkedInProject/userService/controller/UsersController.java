package com.purushotam.LinkedInProject.userService.controller;

import com.purushotam.LinkedInProject.userService.dto.UsersDto;
import com.purushotam.LinkedInProject.userService.service.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UsersController {
    private final UsersService usersService;

    @PostMapping("/signup")
    public ResponseEntity<UsersDto> signup(@RequestBody UsersDto user){
        return new ResponseEntity<>(usersService.signup(user), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UsersDto user){
        return new ResponseEntity<>(usersService.login(user),HttpStatus.OK);
    }
}
