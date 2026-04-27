package com.example.hockey.schedule.repository;

import com.example.hockey.schedule.model.Standing;

import reactor.core.publisher.Mono;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface StandingRepository extends ReactiveMongoRepository<Standing, String> {
    // Find a standing by team name
    Mono<Standing> findByTeamName(String teamName);
}
