package com.purushotam.LinkedInProject.connectionService.service;

import com.purushotam.LinkedInProject.connectionService.dto.PersonDto;
import com.purushotam.LinkedInProject.connectionService.repository.PersonRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConnectionService {
    private final PersonRepo personRepo;


    public List<PersonDto> get2ndDegreeConnections(Long userId) {
        return personRepo.get2ndDegreeConnections(userId);
    }
}
