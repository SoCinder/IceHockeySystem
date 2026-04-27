package com.example.hockey.gateway.model;


import java.time.LocalDateTime;

public record MatchDTO(
    String id,
    String homeTeamId,
    String homeTeamName,
    String awayTeamId,
    String awayTeamName,
    LocalDateTime matchDate,
    String location,
    Integer homeScore,
    Integer awayScore,
    String refereeFirstName,
    String refereeLastName,
    String captainHomeFirstName,
    String captainHomeLastName,
    String captainAwayFirstName,
    String captainAwayLastName
) {}
