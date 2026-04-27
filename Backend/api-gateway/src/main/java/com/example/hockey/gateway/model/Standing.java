package com.example.hockey.gateway.model;

public record Standing(
	    String id,
	    String teamName,
	    int played,
	    int wins,
	    int draws,
	    int losses,
	    int goalsFor,
	    int goalsAgainst,
	    int points
	) {}
