package com.example.hockey.gateway.model;


import java.time.LocalDateTime;

public record Match(
    String id,
    String homeTeam,
    String awayTeam,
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
