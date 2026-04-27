package com.example.hockey.gateway.model;

public record Player(
	    String id,
	    String firstName,
	    String lastName,
	    String position,
	    int jerseyNumber,
	    int age,
	    String teamId
	) {}
