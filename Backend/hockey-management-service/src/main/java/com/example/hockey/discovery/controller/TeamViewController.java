package com.example.hockey.discovery.controller;

import com.example.hockey.discovery.model.Team;
import com.example.hockey.discovery.service.TeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.spring6.context.webflux.ReactiveDataDriverContextVariable;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/teams")
public class TeamViewController {

    private final TeamService teamService;

    public TeamViewController(TeamService teamService) {
        this.teamService = teamService;
    }

    // Show all teams + blank form
    @GetMapping
    public String teams(Model model) {
        model.addAttribute("teams", new ReactiveDataDriverContextVariable(teamService.findAll(), 1));
        model.addAttribute("team", new Team()); // blank object for form binding
        return "teams";
    }

    // Save or update a team (reactive)
    @PostMapping
    public Mono<String> saveTeam(@ModelAttribute Team team) {
        return teamService.save(team)
                .thenReturn("redirect:/teams");
    }

    // Edit existing team (pre-fill form)
    @GetMapping("/edit/{id}")
    public Mono<String> editTeam(@PathVariable String id, Model model) {
        return teamService.findById(id)
                .map(found -> {
                    model.addAttribute("team", found);
                    model.addAttribute("teams", new ReactiveDataDriverContextVariable(teamService.findAll(), 1));
                    return "teams";
                });
    }

    // Delete team (reactive)
    @GetMapping("/delete/{id}")
    public Mono<String> deleteTeam(@PathVariable String id) {
        return teamService.deleteById(id)
                .thenReturn("redirect:/teams");
    }
}
