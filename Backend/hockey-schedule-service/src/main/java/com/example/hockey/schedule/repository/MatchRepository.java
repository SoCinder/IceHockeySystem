package com.example.hockey.schedule.repository;

import com.example.hockey.schedule.model.Match;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

public interface MatchRepository extends ReactiveMongoRepository<Match, String> {

    // Find matches where a team is either home or away
    Flux<Match> findByHomeTeamOrAwayTeam(String homeTeam, String awayTeam);

    // Find matches by home team only
    Flux<Match> findByHomeTeam(String homeTeam);

    // Find matches by away team only
    Flux<Match> findByAwayTeam(String awayTeam);

    // Find matches by referee
    Flux<Match> findByRefereeFirstNameAndRefereeLastName(String refereeFirstName, String refereeLastName);

    // Find matches by captain (home or away)
    Flux<Match> findByCaptainHomeFirstNameAndCaptainHomeLastName(String firstName, String lastName);
    Flux<Match> findByCaptainAwayFirstNameAndCaptainAwayLastName(String firstName, String lastName);

    // Find matches in a date range
    Flux<Match> findByMatchDateBetween(LocalDateTime start, LocalDateTime end);

    // --- Conflict detection methods ---
    Flux<Match> findByMatchDateAndHomeTeamOrAwayTeam(LocalDateTime matchDate, String homeTeam, String awayTeam);

    Flux<Match> findByMatchDateAndRefereeFirstNameAndRefereeLastName(LocalDateTime matchDate,
                                                                     String refereeFirstName,
                                                                     String refereeLastName);
}
