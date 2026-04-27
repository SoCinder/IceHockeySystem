package com.example.hockey.discovery.repository;

import com.example.hockey.discovery.model.Player;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface PlayerRepository extends ReactiveMongoRepository<Player, String> {
    // Find players by first name
    Flux<Player> findByFirstName(String firstName);

    // Find players by last name
    Flux<Player> findByLastName(String lastName);

    // Find players by teamId
    Flux<Player> findByTeamId(String teamId);
}
