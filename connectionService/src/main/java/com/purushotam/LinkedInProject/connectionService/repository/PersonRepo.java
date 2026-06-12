package com.purushotam.LinkedInProject.connectionService.repository;

import com.purushotam.LinkedInProject.connectionService.dto.PersonDto;
import com.purushotam.LinkedInProject.connectionService.entity.Person;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepo extends Neo4jRepository<Person, Long> {

    Optional<Person> getPersonByUserId(Long userId);

    @Query("MATCH (personA:Person {userId : $userId}) -[:CONNECTED_TO*2]- (personB:Person) "+
            "RETURN personB")
    List<PersonDto> get2ndDegreeConnections(Long userId);
}
