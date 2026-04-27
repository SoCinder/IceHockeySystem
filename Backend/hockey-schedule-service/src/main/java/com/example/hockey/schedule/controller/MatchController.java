package com.example.hockey.schedule.controller;

import com.example.hockey.schedule.model.Match;
import com.example.hockey.schedule.service.MatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/matches")
public class MatchController {
    private final MatchService service;

    public MatchController(MatchService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Match> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Match> getById(@PathVariable String id) {
        return service.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Match not found")));
    }

    @GetMapping("/by-team/{team}")
    public Flux<Match> getByTeam(@PathVariable String team) {
        return service.findByTeam(team);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Match> create(@Valid @RequestBody Match match) {
        return service.save(match);
    }

    @PutMapping("/{id}")
    public Mono<Match> update(@PathVariable String id, @Valid @RequestBody Match match) {
        return service.update(id, match);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable String id) {
        return service.deleteById(id);
    }
}
