package com.example.hockey.schedule.controller;

import com.example.hockey.schedule.service.MatchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.thymeleaf.spring6.context.webflux.ReactiveDataDriverContextVariable;

@Controller
public class MatchViewController {

    private final MatchService service;

    public MatchViewController(MatchService service) {
        this.service = service;
    }

    @GetMapping("/matches")
    public String matches(Model model) {
        model.addAttribute("matches", new ReactiveDataDriverContextVariable(service.findAll(), 1));
        return "matches";
    }
}
