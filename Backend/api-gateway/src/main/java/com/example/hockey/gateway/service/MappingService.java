package com.example.hockey.gateway.service;

import com.example.hockey.gateway.model.*;
import reactor.core.publisher.Flux;

import java.util.Map;

public class MappingService {

    public static PlayerDTO toPlayerDTO(Player p, Map<String, String> teamMap) {
        return new PlayerDTO(
            p.id(),
            p.firstName(),
            p.lastName(),
            p.position(),
            p.jerseyNumber(),
            p.age(),
            p.teamId(),
            teamMap.getOrDefault(p.teamId(), "Unknown")
        );
    }

    public static TeamDTO toTeamDTO(Team t, int playerCount) {
        return new TeamDTO(
            t.id(),
            t.name(),
            t.city(),
            t.founded(),
            t.coachName(),
            playerCount
        );
    }

    public static MatchDTO toMatchDTO(Match m, Map<String, String> teamMap) {
        return new MatchDTO(
            m.id(),
            m.homeTeam(),
            teamMap.getOrDefault(m.homeTeam(), "Unknown"),
            m.awayTeam(),
            teamMap.getOrDefault(m.awayTeam(), "Unknown"),
            m.matchDate(),
            m.location(),
            m.homeScore(),
            m.awayScore(),
            m.refereeFirstName(),
            m.refereeLastName(),
            m.captainHomeFirstName(),
            m.captainHomeLastName(),
            m.captainAwayFirstName(),
            m.captainAwayLastName()
        );
    }

    public static StandingDTO toStandingDTO(Standing s, Map<String, Team> teamMap) {
        Team team = teamMap.getOrDefault(s.teamName(), new Team("", s.teamName(), "Unknown", "", ""));
        return new StandingDTO(
            s.id(),
            team.id(),
            s.teamName(),
            team.city(),
            team.coachName(),
            s.played(),
            s.wins(),
            s.draws(),
            s.losses(),
            s.goalsFor(),
            s.goalsAgainst(),
            s.points()
        );
    }

    // ✅ These are the methods your controller is calling
    public static Flux<PlayerDTO> mapPlayersWithTeams(Flux<Player> players, Flux<Team> teams) {
        return teams.collectMap(Team::id, Team::name)
                .flatMapMany(teamMap ->
                        players.map(p -> toPlayerDTO(p, teamMap))
                );
    }

    public static Flux<MatchDTO> mapMatchesWithTeams(Flux<Match> matches, Flux<Team> teams) {
        return teams.collectMap(Team::id, Team::name)
                .flatMapMany(teamMap ->
                        matches.map(m -> toMatchDTO(m, teamMap))
                );
    }

    public static Flux<StandingDTO> mapStandingsWithTeams(Flux<Standing> standings, Flux<Team> teams) {
        return teams.collectMap(Team::name, team -> team)
                .flatMapMany(teamMap ->
                        standings.map(s -> toStandingDTO(s, teamMap))
                );
    }
}
