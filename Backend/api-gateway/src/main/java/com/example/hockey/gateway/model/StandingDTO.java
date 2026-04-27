package com.example.hockey.gateway.model;

public record StandingDTO(
	    String id,
	    String teamId,
	    String teamName,
	    String city,
	    String coachName,
	    int played,
	    int wins,
	    int draws,
	    int losses,
	    int goalsFor,
	    int goalsAgainst,
	    int points
	) {}
