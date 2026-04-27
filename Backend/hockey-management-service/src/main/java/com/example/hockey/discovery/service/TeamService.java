package com.example.hockey.discovery.service;

import com.example.hockey.discovery.model.Team;
import com.example.hockey.discovery.repository.TeamRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class TeamService {
    private final TeamRepository repo;

    public TeamService(TeamRepository repo) {
        this.repo = repo;
    }

    // Get all teams
    public Flux<Team> findAll() {
        return repo.findAll();
    }

    // Get team by ID
    public Mono<Team> findById(String id) {
        return repo.findById(id);
    }

    // Search teams by name (Step 4)
    public Flux<Team> findByName(String name) {
        return repo.findByName(name);
    }

    // Save a new team
    public Mono<Team> save(Team team) {
        return repo.save(team);
    }

    // Update an existing team
    public Mono<Team> update(String id, Team team) {
        return repo.findById(id)
                   .flatMap(existing -> {
                       existing.setName(team.getName());
                       existing.setCity(team.getCity());
                       existing.setFounded(team.getFounded());
                       existing.setCoachName(team.getCoachName());
                       return repo.save(existing);
                   });
    }

    // Delete a team by ID
    public Mono<Void> deleteById(String id) {
        return repo.deleteById(id);
    }
}
