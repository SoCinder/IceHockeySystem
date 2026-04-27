package com.example.hockey.schedule.service;

import com.example.hockey.schedule.model.Match;
import com.example.hockey.schedule.repository.MatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class MatchService {
    private final MatchRepository repo;
    private final WebClient.Builder webClientBuilder;
    private final StandingsService standingsService; // NEW

    public MatchService(MatchRepository repo, WebClient.Builder webClientBuilder, StandingsService standingsService) {
        this.repo = repo;
        this.webClientBuilder = webClientBuilder;
        this.standingsService = standingsService;
    }

    public Flux<Match> findAll() { return repo.findAll(); }
    public Mono<Match> findById(String id) { return repo.findById(id); }
    public Flux<Match> findByTeam(String team) { return repo.findByHomeTeamOrAwayTeam(team, team); }

    public Mono<Match> save(Match match) {
        if (match.getHomeScore() == null) match.setHomeScore(0);
        if (match.getAwayScore() == null) match.setAwayScore(0);

        Mono<Boolean> homeExists = checkTeamExists(match.getHomeTeam());
        Mono<Boolean> awayExists = checkTeamExists(match.getAwayTeam());

        Mono<Boolean> homeCaptainOk = checkCaptainBelongsToTeam(
                match.getCaptainHomeFirstName(), match.getCaptainHomeLastName(), match.getHomeTeam());
        Mono<Boolean> awayCaptainOk = checkCaptainBelongsToTeam(
                match.getCaptainAwayFirstName(), match.getCaptainAwayLastName(), match.getAwayTeam());
        Mono<Boolean> refereeOk = checkRefereeNeutral(
                match.getRefereeFirstName(), match.getRefereeLastName(), match.getHomeTeam(), match.getAwayTeam());

        // Conflict checks
        Mono<Boolean> teamConflict = repo
                .findByMatchDateAndHomeTeamOrAwayTeam(match.getMatchDate(), match.getHomeTeam(), match.getAwayTeam())
                .hasElements()
                .map(hasConflict -> !hasConflict);

        Mono<Boolean> refereeConflict = repo
                .findByMatchDateAndRefereeFirstNameAndRefereeLastName(match.getMatchDate(),
                        match.getRefereeFirstName(), match.getRefereeLastName())
                .hasElements()
                .map(hasConflict -> !hasConflict);

        return Mono.zip(homeExists, awayExists, homeCaptainOk, awayCaptainOk, refereeOk, teamConflict, refereeConflict)
                .flatMap(tuple -> {
                    boolean teamsValid = tuple.getT1() && tuple.getT2();
                    boolean playersValid = tuple.getT3() && tuple.getT4() && tuple.getT5();
                    boolean noTeamConflict = tuple.getT6();
                    boolean noRefConflict = tuple.getT7();

                    if (teamsValid && playersValid && noTeamConflict && noRefConflict) {
                        return repo.save(match)
                                .flatMap(savedMatch -> standingsService.updateStandings(savedMatch)
                                        .thenReturn(savedMatch)); // <-- update standings after saving
                    }
                    return Mono.error(new RuntimeException("Validation failed: team/player mismatch or scheduling conflict"));
                });
    }

    public Mono<Match> update(String id, Match match) {
        return repo.findById(id)
                .flatMap(existing -> {
                    existing.setHomeTeam(match.getHomeTeam());
                    existing.setAwayTeam(match.getAwayTeam());
                    existing.setMatchDate(match.getMatchDate());
                    existing.setLocation(match.getLocation());
                    existing.setHomeScore(match.getHomeScore());
                    existing.setAwayScore(match.getAwayScore());
                    existing.setRefereeFirstName(match.getRefereeFirstName());
                    existing.setRefereeLastName(match.getRefereeLastName());
                    existing.setCaptainHomeFirstName(match.getCaptainHomeFirstName());
                    existing.setCaptainHomeLastName(match.getCaptainHomeLastName());
                    existing.setCaptainAwayFirstName(match.getCaptainAwayFirstName());
                    existing.setCaptainAwayLastName(match.getCaptainAwayLastName());
                    return repo.save(existing)
                            .flatMap(updatedMatch -> standingsService.updateStandings(updatedMatch)
                                    .thenReturn(updatedMatch)); // <-- update standings after update
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Match not found")));
    }

    public Mono<Void> deleteById(String id) { return repo.deleteById(id); }

    // --- Helper methods ---

    private Mono<Boolean> checkTeamExists(String teamName) {
        return webClientBuilder.build()
                .get()
                .uri("http://hockey-management-service/api/teams?name=" + teamName)
                .retrieve()
                .bodyToFlux(Object.class)
                .hasElements()
                .onErrorReturn(false);
    }

    private Mono<Boolean> checkCaptainBelongsToTeam(String firstName, String lastName, String teamName) {
        return webClientBuilder.build()
                .get()
                .uri("http://hockey-management-service/api/players?firstName=" + firstName + "&lastName=" + lastName)
                .retrieve()
                .bodyToFlux(Map.class)
                .any(player -> teamName.equalsIgnoreCase((String) player.get("teamId")))
                .onErrorReturn(false);
    }

    private Mono<Boolean> checkRefereeNeutral(String firstName, String lastName, String homeTeam, String awayTeam) {
        return webClientBuilder.build()
                .get()
                .uri("http://hockey-management-service/api/players?firstName=" + firstName + "&lastName=" + lastName)
                .retrieve()
                .bodyToFlux(Map.class)
                .any(player -> {
                    String teamId = (String) player.get("teamId");
                    return !homeTeam.equalsIgnoreCase(teamId) && !awayTeam.equalsIgnoreCase(teamId);
                })
                .onErrorReturn(false);
    }
}
