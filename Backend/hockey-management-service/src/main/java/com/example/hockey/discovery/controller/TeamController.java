package com.example.hockey.discovery.controller;

import com.example.hockey.discovery.model.Team;
import com.example.hockey.discovery.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/teams")
public class TeamController {
    private final TeamService service;

    public TeamController(TeamService service) {
        this.service = service;
    }

    // Get all teams
    @GetMapping
    public Flux<Team> getAll() {
        return service.findAll();
    }

    // Get team by ID
    @GetMapping("/{id}")
    public Mono<Team> getById(@PathVariable String id) {
        return service.findById(id);
    }

    // Search teams by name (Step 4)
    @GetMapping(params = "name")
    public Flux<Team> getByName(@RequestParam String name) {
        return service.findByName(name);
    }

    // Create a new team
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Team> create(@Valid @RequestBody Team team) {
        return service.save(team);
    }

    // Update an existing team
    @PutMapping("/{id}")
    public Mono<Team> update(@PathVariable String id, @Valid @RequestBody Team team) {
        return service.update(id, team);
    }

    // Delete a team by ID
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable String id) {
        return service.deleteById(id);
    }
}
