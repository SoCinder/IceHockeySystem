package com.example.hockey.schedule.service;

import com.example.hockey.schedule.model.Match;
import com.example.hockey.schedule.model.Standing;
import com.example.hockey.schedule.repository.StandingRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class StandingsService {

    private final StandingRepository repo;

    public StandingsService(StandingRepository repo) {
        this.repo = repo;
    }

    public Mono<Void> updateStandings(Match match) {
        Mono<Standing> homeMono = repo.findByTeamName(match.getHomeTeam())
                .defaultIfEmpty(new Standing(match.getHomeTeam()));
        Mono<Standing> awayMono = repo.findByTeamName(match.getAwayTeam())
                .defaultIfEmpty(new Standing(match.getAwayTeam()));

        return Mono.zip(homeMono, awayMono)
                .flatMap(tuple -> {
                    Standing home = tuple.getT1();
                    Standing away = tuple.getT2();

                    // Update played count
                    home.setPlayed(home.getPlayed() + 1);
                    away.setPlayed(away.getPlayed() + 1);

                    // Update goals
                    home.setGoalsFor(home.getGoalsFor() + match.getHomeScore());
                    home.setGoalsAgainst(home.getGoalsAgainst() + match.getAwayScore());
                    away.setGoalsFor(away.getGoalsFor() + match.getAwayScore());
                    away.setGoalsAgainst(away.getGoalsAgainst() + match.getHomeScore());

                    // Update results
                    if (match.getHomeScore() > match.getAwayScore()) {
                        home.setWins(home.getWins() + 1);
                        home.setPoints(home.getPoints() + 3);
                        away.setLosses(away.getLosses() + 1);
                    } else if (match.getHomeScore() < match.getAwayScore()) {
                        away.setWins(away.getWins() + 1);
                        away.setPoints(away.getPoints() + 3);
                        home.setLosses(home.getLosses() + 1);
                    } else {
                        home.setDraws(home.getDraws() + 1);
                        away.setDraws(away.getDraws() + 1);
                        home.setPoints(home.getPoints() + 1);
                        away.setPoints(away.getPoints() + 1);
                    }

                    return repo.save(home).then(repo.save(away));
                })
                .then();
    }
}
