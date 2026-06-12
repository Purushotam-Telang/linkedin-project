package com.purushotam.LinkedInProject.connectionService.controller;

import com.purushotam.LinkedInProject.connectionService.dto.PersonDto;
import com.purushotam.LinkedInProject.connectionService.service.ConnectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ConnectionController {
    private final ConnectionService connectionService;

    @GetMapping("/{userId}/conn")
    public ResponseEntity<List<PersonDto>> get2ndDegreeConnections(@PathVariable Long userId) {
        return ResponseEntity.ok(connectionService.get2ndDegreeConnections(userId));
    }

}
