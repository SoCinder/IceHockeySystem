package com.example.hockey.schedule.controller;

import com.example.hockey.schedule.model.Standing;
import com.example.hockey.schedule.repository.StandingRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Comparator;

@RestController
public class StandingsController {

    private final StandingRepository repo;

    public StandingsController(StandingRepository repo) {
        this.repo = repo;
    }

    // Return all standings sorted by points, then goal difference
    @GetMapping("/api/standings")
    public Flux<Standing> getStandings() {
        return repo.findAll()
                .sort(Comparator.comparingInt(Standing::getPoints).reversed()
                        .thenComparingInt(s -> (s.getGoalsFor() - s.getGoalsAgainst()))
                        .reversed());
    }
}
