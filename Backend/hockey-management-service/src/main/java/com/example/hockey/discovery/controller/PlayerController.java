package com.example.hockey.discovery.controller;

import com.example.hockey.discovery.model.Player;
import com.example.hockey.discovery.service.PlayerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/players")
public class PlayerController {
    private final PlayerService service;

    public PlayerController(PlayerService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Player> getAll(
            @RequestParam(name = "firstName", required = false) String firstName,
            @RequestParam(name = "lastName", required = false) String lastName) {
        if (firstName != null && !firstName.trim().isEmpty()) {
            return service.findByFirstName(firstName);
        } else if (lastName != null && !lastName.trim().isEmpty()) {
            return service.findByLastName(lastName);
        }
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Player> getById(@PathVariable String id) {
        return service.findById(id);
    }

    @GetMapping("/by-team/{teamId}")
    public Flux<Player> getByTeam(@PathVariable String teamId) {
        return service.findByTeamId(teamId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Player> create(@Valid @RequestBody Player player) {
        return service.save(player);
    }

    @PutMapping("/{id}")
    public Mono<Player> update(@PathVariable String id, @Valid @RequestBody Player player) {
        return service.update(id, player);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable String id) {
        return service.deleteById(id);
    }
}
