package com.example.hockey.gateway.controller;

import com.example.hockey.gateway.model.*;
import com.example.hockey.gateway.service.MappingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@RestController
public class AggregationController {

    private final WebClient.Builder webClientBuilder;

    // Inject the @LoadBalanced WebClient.Builder
    public AggregationController(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @GetMapping("/api/players-view")
    public Flux<PlayerDTO> playersView() {
        WebClient managementClient = webClientBuilder.baseUrl("http://HOCKEY-MANAGEMENT-SERVICE").build();

        Flux<Player> players = managementClient.get().uri("/api/players")
                .retrieve().bodyToFlux(Player.class);

        Flux<Team> teams = managementClient.get().uri("/api/teams")
                .retrieve().bodyToFlux(Team.class);

        return MappingService.mapPlayersWithTeams(players, teams);
    }

    @GetMapping("/api/matches-view")
    public Flux<MatchDTO> matchesView() {
        WebClient scheduleClient = webClientBuilder.baseUrl("http://HOCKEY-SCHEDULE-SERVICE").build();
        WebClient managementClient = webClientBuilder.baseUrl("http://HOCKEY-MANAGEMENT-SERVICE").build();

        Flux<Match> matches = scheduleClient.get().uri("/api/matches")
                .retrieve().bodyToFlux(Match.class);

        Flux<Team> teams = managementClient.get().uri("/api/teams")
                .retrieve().bodyToFlux(Team.class);

        return MappingService.mapMatchesWithTeams(matches, teams);
    }

    @GetMapping("/api/standings-view")
    public Flux<StandingDTO> standingsView() {
        WebClient scheduleClient = webClientBuilder.baseUrl("http://HOCKEY-SCHEDULE-SERVICE").build();
        WebClient managementClient = webClientBuilder.baseUrl("http://HOCKEY-MANAGEMENT-SERVICE").build();

        Flux<Standing> standings = scheduleClient.get().uri("/api/standings")
                .retrieve().bodyToFlux(Standing.class);

        Flux<Team> teams = managementClient.get().uri("/api/teams")
                .retrieve().bodyToFlux(Team.class);

        return MappingService.mapStandingsWithTeams(standings, teams);
    }
}
