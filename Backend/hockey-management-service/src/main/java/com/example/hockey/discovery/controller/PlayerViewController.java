package com.example.hockey.discovery.controller;

import com.example.hockey.discovery.model.Player;
import com.example.hockey.discovery.service.PlayerService;
import com.example.hockey.discovery.service.TeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.spring6.context.webflux.ReactiveDataDriverContextVariable;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/players")
public class PlayerViewController {

    private final PlayerService playerService;
    private final TeamService teamService;

    public PlayerViewController(PlayerService playerService, TeamService teamService) {
        this.playerService = playerService;
        this.teamService = teamService;
    }

    // Show all players + blank form
    @GetMapping
    public String players(Model model) {
        model.addAttribute("players", new ReactiveDataDriverContextVariable(playerService.findAll(), 1));
        model.addAttribute("player", new Player()); // blank object for form binding
        model.addAttribute("teams", teamService.findAll()); // for dropdown
        return "players";
    }

    // Save or update a player (reactive)
    @PostMapping
    public Mono<String> savePlayer(@ModelAttribute Player player) {
        return playerService.save(player)
                .thenReturn("redirect:/players");
    }

    // Edit existing player (pre-fill form)
    @GetMapping("/edit/{id}")
    public Mono<String> editPlayer(@PathVariable String id, Model model) {
        return playerService.findById(id)
                .map(found -> {
                    model.addAttribute("player", found);
                    model.addAttribute("players", new ReactiveDataDriverContextVariable(playerService.findAll(), 1));
                    model.addAttribute("teams", teamService.findAll());
                    return "players";
                });
    }

    // Delete player (reactive)
    @GetMapping("/delete/{id}")
    public Mono<String> deletePlayer(@PathVariable String id) {
        return playerService.deleteById(id)
                .thenReturn("redirect:/players");
    }
}
