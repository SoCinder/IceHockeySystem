package com.example.hockey.discovery.repository;

import com.example.hockey.discovery.model.Team;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface TeamRepository extends ReactiveMongoRepository<Team, String> {

    // Custom query method to find teams by name
    Flux<Team> findByName(String name);
}
