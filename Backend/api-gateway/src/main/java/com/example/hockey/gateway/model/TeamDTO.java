package com.example.hockey.gateway.model;

public record TeamDTO(
	    String id,
	    String name,
	    String city,
	    String founded,
	    String coachName,
	    int playerCount
	) {}
